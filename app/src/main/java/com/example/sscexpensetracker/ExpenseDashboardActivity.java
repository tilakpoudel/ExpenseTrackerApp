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
 * category breakdown, category filters, live expense list, and long-press CRUD.
 */
public class ExpenseDashboardActivity extends AppCompatActivity {

    private ExpenseDBHelper dbHelper;
    private RecyclerView recyclerViewDashboardExpenses;
    private TextView tvDashboardTotalSpent, tvCategoryBreakdown;
    private String selectedCategoryFilter = "All";

    // Filter Buttons
    private Button btnFilterAll, btnFilterFood, btnFilterTransport, btnFilterUtilities, btnFilterShopping;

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

            btnFilterAll = findViewById(R.id.btnFilterAll);
            btnFilterFood = findViewById(R.id.btnFilterFood);
            btnFilterTransport = findViewById(R.id.btnFilterTransport);
            btnFilterUtilities = findViewById(R.id.btnFilterUtilities);
            btnFilterShopping = findViewById(R.id.btnFilterShopping);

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

            // View List Action -> Opens SQLiteCrudDemoActivity
            Button btnViewListAction = findViewById(R.id.btnViewListAction);
            if (btnViewListAction != null) {
                btnViewListAction.setOnClickListener(v -> {
                    Intent intent = new Intent(ExpenseDashboardActivity.this, SQLiteCrudDemoActivity.class);
                    startActivity(intent);
                });
            }

            // Map Action -> Opens GoogleMapsDemoActivity (Unit 7 Maps)
            Button btnMapAction = findViewById(R.id.btnMapAction);
            if (btnMapAction != null) {
                btnMapAction.setOnClickListener(v -> {
                    Intent intent = new Intent(ExpenseDashboardActivity.this, GoogleMapsDemoActivity.class);
                    startActivity(intent);
                });
            }

            // Filter Action
            Button btnFilterAction = findViewById(R.id.btnFilterAction);
            if (btnFilterAction != null) {
                btnFilterAction.setOnClickListener(v -> {
                    Toast.makeText(this, "Lab 6/7 Scaffold: Week/Month/Category filtering.", Toast.LENGTH_SHORT).show();
                });
            }

            // Export Action
            Button btnExportAction = findViewById(R.id.btnExportAction);
            if (btnExportAction != null) {
                btnExportAction.setOnClickListener(v -> {
                    Toast.makeText(this, "Lab 9 Scaffold: Export to CSV/PDF from SQLite database.", Toast.LENGTH_SHORT).show();
                });
            }

            setupFilterListeners();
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

    private void setupFilterListeners() {
        if (btnFilterAll != null) btnFilterAll.setOnClickListener(v -> applyCategoryFilter("All", btnFilterAll));
        if (btnFilterFood != null) btnFilterFood.setOnClickListener(v -> applyCategoryFilter("Food & Dining", btnFilterFood));
        if (btnFilterTransport != null) btnFilterTransport.setOnClickListener(v -> applyCategoryFilter("Transportation", btnFilterTransport));
        if (btnFilterUtilities != null) btnFilterUtilities.setOnClickListener(v -> applyCategoryFilter("Utilities & Bills", btnFilterUtilities));
        if (btnFilterShopping != null) btnFilterShopping.setOnClickListener(v -> applyCategoryFilter("Shopping", btnFilterShopping));
    }

    private void applyCategoryFilter(String category, Button clickedButton) {
        selectedCategoryFilter = category;
        highlightActiveButton(clickedButton);
        loadDashboardData();
    }

    private void highlightActiveButton(Button active) {
        Button[] allButtons = {btnFilterAll, btnFilterFood, btnFilterTransport, btnFilterUtilities, btnFilterShopping};
        for (Button btn : allButtons) {
            if (btn != null) {
                btn.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
            }
        }
        if (active != null) {
            active.setBackgroundColor(getResources().getColor(R.color.primary_green));
        }
    }

    private void loadDashboardData() {
        try {
            List<ExpenseItem> filteredList = new ArrayList<>();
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

                    ExpenseItem item = new ExpenseItem(id, title, String.valueOf(amount), category, date);
                    totalSpent += amount;

                    double currentCatTotal = categoryMap.getOrDefault(category, 0.0);
                    categoryMap.put(category, currentCatTotal + amount);

                    if (selectedCategoryFilter.equals("All") || category.equalsIgnoreCase(selectedCategoryFilter)) {
                        filteredList.add(item);
                    }
                }
                cursor.close();
            }

            if (tvDashboardTotalSpent != null) {
                tvDashboardTotalSpent.setText(String.format(Locale.getDefault(), "$%.2f", totalSpent));
            }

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

            if (recyclerViewDashboardExpenses != null) {
                ExpenseAdapter adapter = new ExpenseAdapter(filteredList);
                adapter.setOnItemLongClickListener((item, position) -> showEditDeleteOptionsDialog(item));
                recyclerViewDashboardExpenses.setAdapter(adapter);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error loading dashboard: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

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

    private void showDeleteConfirmationDialog(ExpenseItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Deletion")
                .setMessage("Are you sure you want to delete \"" + item.getTitle() + "\" ($" + item.getAmount() + ")?")
                .setPositiveButton("Delete", (dialog, which) -> deleteRecordFromDb(item.getId()))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteRecordFromDb(long id) {
        int rows = dbHelper.deleteExpense(id);
        if (rows > 0) {
            Toast.makeText(this, "Record deleted successfully!", Toast.LENGTH_SHORT).show();
            loadDashboardData();
        } else {
            Toast.makeText(this, "Error deleting record", Toast.LENGTH_SHORT).show();
        }
    }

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
