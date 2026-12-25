package com.example.sscexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * AddExpenseActivity manages the enhanced expense form.
 * Saves record to SQLite DB and redirects back to ExpenseDashboardActivity.
 */
public class AddExpenseActivity extends AppCompatActivity {

    private EditText etExpenseTitle;
    private EditText etExpenseAmount;
    private Spinner spinnerCategory;
    private RadioGroup rgPaymentMethod;
    private CheckBox cbRecurring;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_add_expense);

            // Enable Action Bar Back Return Button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Add Expense Form");
            }

            // Bind UI widgets by their IDs
            etExpenseTitle = findViewById(R.id.etExpenseTitle);
            etExpenseAmount = findViewById(R.id.etExpenseAmount);
            spinnerCategory = findViewById(R.id.spinnerCategory);
            rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
            cbRecurring = findViewById(R.id.cbRecurring);
            Button btnSaveExpense = findViewById(R.id.btnSaveExpense);

            setupCategorySpinner();

            if (btnSaveExpense != null) {
                btnSaveExpense.setOnClickListener(v -> validateAndShowConfirmation());
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error loading form: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void setupCategorySpinner() {
        if (spinnerCategory != null) {
            ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                    this,
                    R.array.expense_categories,
                    android.R.layout.simple_spinner_item
            );
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerCategory.setAdapter(adapter);
        }
    }

    private void validateAndShowConfirmation() {
        String title = etExpenseTitle.getText().toString().trim();
        String amountStr = etExpenseAmount.getText().toString().trim();
        String category = spinnerCategory != null ? spinnerCategory.getSelectedItem().toString() : "";

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(amountStr)) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        if (spinnerCategory == null || spinnerCategory.getSelectedItemPosition() == 0) {
            Toast.makeText(this, R.string.error_select_category, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                Toast.makeText(this, R.string.error_invalid_amount, Toast.LENGTH_SHORT).show();
                return;
            }

            String paymentMethod = "Cash";
            if (rgPaymentMethod != null && rgPaymentMethod.getCheckedRadioButtonId() != -1) {
                RadioButton rb = findViewById(rgPaymentMethod.getCheckedRadioButtonId());
                if (rb != null) paymentMethod = rb.getText().toString();
            }

            boolean isRecurring = cbRecurring != null && cbRecurring.isChecked();

            showConfirmationModal(title, amount, category, paymentMethod, isRecurring);

        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_invalid_amount, Toast.LENGTH_SHORT).show();
        }
    }

    private void showConfirmationModal(String title, double amount, String category, String paymentMethod, boolean isRecurring) {
        String message = "Title: " + title + "\n" +
                "Amount: $" + amount + "\n" +
                "Category: " + category + "\n" +
                "Payment: " + paymentMethod + "\n" +
                "Recurring: " + (isRecurring ? "Yes" : "No");

        new AlertDialog.Builder(this)
                .setTitle("Confirm Expense Entry")
                .setMessage(message)
                .setPositiveButton("Confirm & Save", (dialog, which) -> saveExpenseAndRedirect(title, amount, category))
                .setNegativeButton("Edit", null)
                .show();
    }

    /**
     * Saves to SQLite database and redirects back to ExpenseDashboardActivity.
     */
    private void saveExpenseAndRedirect(String title, double amount, String category) {
        ExpenseDBHelper dbHelper = new ExpenseDBHelper(this);
        String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        long result = dbHelper.insertExpense(title, amount, category, currentDate);

        if (result != -1) {
            Toast.makeText(this, "Expense saved successfully!", Toast.LENGTH_SHORT).show();

            // Redirect back to ExpenseDashboardActivity
            Intent intent = new Intent(AddExpenseActivity.this, ExpenseDashboardActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Error saving to database", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
