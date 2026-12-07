package com.example.sscexpensetracker;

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

/**
 * AddExpenseActivity manages the enhanced expense form.
 * Demonstrates confirmation popup modal (AlertDialog) before saving,
 * and displaying the reusable CustomNotificationFragment banner upon success.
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

    /**
     * Validates input fields and shows a confirmation popup modal (AlertDialog)
     * before finalizing saving.
     */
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

            // Show Confirmation Popup Modal (AlertDialog)
            showConfirmationModal(title, amount, category, paymentMethod, isRecurring);

        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_invalid_amount, Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Displays a confirmation dialog showing user-entered data before saving.
     */
    private void showConfirmationModal(String title, double amount, String category, String paymentMethod, boolean isRecurring) {
        String message = "Title: " + title + "\n" +
                "Amount: $" + amount + "\n" +
                "Category: " + category + "\n" +
                "Payment: " + paymentMethod + "\n" +
                "Recurring: " + (isRecurring ? "Yes" : "No");

        new AlertDialog.Builder(this)
                .setTitle("Confirm Expense Entry")
                .setMessage(message)
                .setPositiveButton("Confirm & Save", (dialog, which) -> {
                    saveExpenseAndShowNotification(title, amount);
                })
                .setNegativeButton("Edit", null)
                .show();
    }

    /**
     * Finalizes saving and displays the reusable CustomNotificationFragment banner.
     */
    private void saveExpenseAndShowNotification(String title, double amount) {
        // Display Custom Notification Fragment Banner
        CustomNotificationFragment notificationFragment = new CustomNotificationFragment();
        notificationFragment.setNotificationContent(
                "Success! Expense Saved",
                "Successfully added \"" + title + "\" ($" + amount + ")"
        );

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.notificationContainer, notificationFragment)
                .commit();

        // Reset form fields
        etExpenseTitle.setText("");
        etExpenseAmount.setText("");
        spinnerCategory.setSelection(0);
        if (rgPaymentMethod != null) rgPaymentMethod.check(R.id.rbCash);
        if (cbRecurring != null) cbRecurring.setChecked(false);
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
