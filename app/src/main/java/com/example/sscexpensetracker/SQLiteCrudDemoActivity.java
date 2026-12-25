package com.example.sscexpensetracker;

import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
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
 * Inserting records, reading via Cursor, and displaying them in a RecyclerView.
 */
public class SQLiteCrudDemoActivity extends AppCompatActivity {

    private ExpenseDBHelper dbHelper;
    private EditText etSqliteTitle, etSqliteAmount;
    private RecyclerView recyclerViewSqlite;
    private ExpenseAdapter adapter;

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
     * INSERT operation: Saves a new record into SQLite database.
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
                String title = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_TITLE));
                double amount = cursor.getDouble(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_AMOUNT));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_CATEGORY));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseDBHelper.COLUMN_DATE));

                list.add(new ExpenseItem(title, String.valueOf(amount), category, date));
            }
            cursor.close();
        }

        if (recyclerViewSqlite != null) {
            adapter = new ExpenseAdapter(list);
            recyclerViewSqlite.setAdapter(adapter);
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
