package com.example.sscexpensetracker;

import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * SQLiteCrudDemoActivity demonstrates Unit 7 SQLite Database CRUD operations:
 * Inserting, Reading, Updating, and Deleting records with long-press support and confirmation modals.
 */
public class SQLiteCrudDemoActivity extends AppCompatActivity {

    private ExpenseDBHelper dbHelper;
    private EditText etSqliteTitle, etSqliteAmount;
    private RecyclerView recyclerViewSqlite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_sqlite_crud_demo);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("SQLite Database CRUD Demo");
            }

            dbHelper = new ExpenseDBHelper(this);

            etSqliteTitle = findViewById(R.id.etSqliteTitle);
            etSqliteAmount = findViewById(R.id.etSqliteAmount);
            Button btnSqliteInsert = findViewById(R.id.btnSqliteInsert);
            recyclerViewSqlite = findViewById(R.id.recyclerViewSqlite);

            if (recyclerViewSqlite != null) {
                recyclerViewSqlite.setLayoutManager(new LinearLayoutManager(this));
            }

            if (btnSqliteInsert != null) {
                btnSqliteInsert.setOnClickListener(v -> insertRecordToDb());
            }

            loadExpensesFromDb();

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * CREATE operation: Saves a new record into SQLite database.
     */
    private void insertRecordToDb() {
        String title = etSqliteTitle.getText().toString().trim();
        String amountStr = etSqliteAmount.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(amountStr)) {
            Toast.makeText(this, "Please enter title and amount", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            long result = dbHelper.insertExpense(title, amount, "General", currentDate);
            if (result != -1) {
                Toast.makeText(this, "Saved to SQLite Database!", Toast.LENGTH_SHORT).show();
                etSqliteTitle.setText("");
                etSqliteAmount.setText("");
                loadExpensesFromDb();
            } else {
                Toast.makeText(this, "Error saving record", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid amount format", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * READ operation: Queries database cursor and populates RecyclerView.
     */
    private void loadExpensesFromDb() {
        List<ExpenseItem> list = new ArrayList<>();
        Cursor cursor = dbHelper.getAllExpenses();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_TITLE));
                double amount = cursor.getDouble(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_AMOUNT));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_CATEGORY));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_DATE));

                list.add(new ExpenseItem(id, title, String.valueOf(amount), category, date));
            }
            cursor.close();
        }

        if (recyclerViewSqlite != null) {
            ExpenseAdapter adapter = new ExpenseAdapter(list);
            
            // Handle long-click on item for Edit / Delete (CRUD)
            adapter.setOnItemLongClickListener((item, position) -> showEditDeleteOptionsDialog(item));

            recyclerViewSqlite.setAdapter(adapter);
        }
    }

    /**
     * Displays a dialog on long-click offering Edit or Delete options.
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
     * Displays a confirmation modal before deleting a record from SQLite.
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
     * UPDATE operation: Shows dialog to edit existing expense title and amount.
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
                            loadExpensesFromDb();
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

    /**
     * DELETE operation: Removes record from SQLite database.
     */
    private void deleteRecordFromDb(long id) {
        int rows = dbHelper.deleteExpense(id);
        if (rows > 0) {
            Toast.makeText(this, "Record deleted successfully!", Toast.LENGTH_SHORT).show();
            loadExpensesFromDb();
        } else {
            Toast.makeText(this, "Error deleting record", Toast.LENGTH_SHORT).show();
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
