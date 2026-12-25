package com.example.sscexpensetracker;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * ExpenseDashboardActivity displays the full live dashboard with summary,
 * category breakdown, live expense list, and long-press CRUD (Edit/Delete with confirmation).
 */
public class ExpenseDashboardActivity extends AppCompatActivity {

    private ExpenseDBHelper dbHelper;
    private RecyclerView recyclerViewDashboardExpenses;
    private TextView tvDashboardTotalSpent, tvCategoryBreakdown;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_expense_dashboard);

            // Enable Action Bar Back Return Button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Expense Tracker Dashboard");
            }

            dbHelper = new ExpenseDBHelper(this);

            tvDashboardTotalSpent = findViewById(R.id.tvDashboardTotalSpent);
            tvCategoryBreakdown = findViewById(R.id.tvCategoryBreakdown);
            recyclerViewDashboardExpenses = findViewById(R.id.recyclerViewDashboardExpenses);

            if (recyclerViewDashboardExpenses != null) {
                recyclerViewDashboardExpenses.setLayoutManager(new LinearLayoutManager(this));
            }

            // Add Expense Button -> Opens AddExpenseActivity
            Button btnAddExpenseAction = findViewById(R.id.btnAddExpenseAction);
            if (btnAddExpenseAction != null) {
                btnAddExpenseAction.setOnClickListener(v -> {
                    Intent intent = new Intent(ExpenseDashboardActivity.this, AddExpenseActivity.class);
                    startActivity(intent);
                });
            }

            loadDashboardData();

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardData();
    }

    /**
     * Loads expenses from SQLite, updates summary, category breakdown, and RecyclerView.
     */
    private void loadDashboardData() {
        try {
            List<ExpenseItem> list = new ArrayList<>();
            Map<String, Double> categoryMap = new HashMap<>();
            double totalSpent = 0.0;

            Cursor cursor = dbHelper.getAllExpenses();
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    long id = cursor.getLong(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_ID));
                    String title = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_TITLE));
                    double amount = cursor.getDouble(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_AMOUNT));
                    String category = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_CATEGORY));
                    String date = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_DATE));

                    list.add(new ExpenseItem(id, title, String.valueOf(amount), category, date));
                    totalSpent += amount;

                    // Accumulate category totals
                    double currentCatTotal = categoryMap.containsKey(category) ? categoryMap.get(category) : 0.0;
                    categoryMap.put(category, currentCatTotal + amount);
                }
                cursor.close();
            }

            // Update Total Spent
            if (tvDashboardTotalSpent != null) {
                tvDashboardTotalSpent.setText(String.format(Locale.getDefault(), "$%.2f", totalSpent));
            }

            // Update Category Breakdown Text
            if (tvCategoryBreakdown != null) {
                if (categoryMap.isEmpty()) {
                    tvCategoryBreakdown.setText("Category Breakdown: No expenses recorded yet.");
                } else {
                    StringBuilder sb = new StringBuilder("Categories: ");
                    for (Map.Entry<String, Double> entry : categoryMap.entrySet()) {
                        sb.append(entry.getKey()).append(": $").append(String.format(Locale.getDefault(), "%.2f", entry.getValue())).append("  ");
                    }
                    tvCategoryBreakdown.setText(sb.toString());
                }
            }

            // Populate RecyclerView with long-press CRUD support
            if (recyclerViewDashboardExpenses != null) {
                ExpenseAdapter adapter = new ExpenseAdapter(list);
                adapter.setOnItemLongClickListener((item, position) -> showEditDeleteOptionsDialog(item));
                recyclerViewDashboardExpenses.setAdapter(adapter);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error loading dashboard: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Displays options dialog on long-click for Edit or Delete.
     */
    private void showEditDeleteOptionsDialog(ExpenseItem item) {
        String[] options = {"Edit Record", "Delete Record"};
        new AlertDialog.Builder(this)
                .setTitle("Manage: " + item.getTitle())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        showEditDialog(item);
                    } else if (which == 1) {
                        showDeleteConfirmationDialog(item);
                    }
                })
                .show();
    }

    /**
     * Displays a confirmation modal before deleting an expense record.
     */
    private void showDeleteConfirmationDialog(ExpenseItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Deletion")
                .setMessage("Are you sure you want to delete \"" + item.getTitle() + "\" ($" + item.getAmount() + ")?")
                .setPositiveButton("Delete", (dialog, which) -> deleteRecordFromDb(item.getId()))
                .setNegativeButton("Cancel", null)
                .show();
    }

    /**
     * DELETE operation: Removes record from SQLite.
     */
    private void deleteRecordFromDb(long id) {
        int rows = dbHelper.deleteExpense(id);
        if (rows > 0) {
            Toast.makeText(this, "Record deleted successfully!", Toast.LENGTH_SHORT).show();
            loadDashboardData();
        } else {
            Toast.makeText(this, "Error deleting record", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * UPDATE operation: Shows dialog to edit title and amount.
     */
    private void showEditDialog(ExpenseItem item) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_edit_expense, null);
        EditText etTitle = dialogView.findViewById(R.id.etEditTitle);
        EditText etAmount = dialogView.findViewById(R.id.etEditAmount);

        etTitle.setText(item.getTitle());
        etAmount.setText(item.getAmount());

        new AlertDialog.Builder(this)
                .setTitle("Edit Expense")
                .setView(dialogView)
                .setPositiveButton("Update", (dialog, which) -> {
                    String newTitle = etTitle.getText().toString().trim();
                    String newAmountStr = etAmount.getText().toString().trim();

                    if (!newTitle.isEmpty() && !newAmountStr.isEmpty()) {
                        try {
                            double newAmount = Double.parseDouble(newAmountStr);
                            dbHelper.updateExpense(item.getId(), newTitle, newAmount, item.getCategory());
                            Toast.makeText(this, "Record updated successfully!", Toast.LENGTH_SHORT).show();
                            loadDashboardData();
                        } catch (NumberFormatException e) {
                            Toast.makeText(this, "Invalid amount format", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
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
