package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerViewDemoActivity demonstrates Unit 6 concepts:
 * RecyclerView, Adapter, ViewHolder, and LinearLayoutManager with sample expense data.
 */
public class RecyclerViewDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_recycler_view_demo);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("RecyclerView Expense List Demo");
            }

            RecyclerView recyclerView = findViewById(R.id.recyclerViewExpenses);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(this));

                // Sample expense list data
                List<ExpenseItem> sampleList = new ArrayList<>();
                sampleList.add(new ExpenseItem("Grocery Shopping", "45.50", "Food & Dining", "Today"));
                sampleList.add(new ExpenseItem("Taxi Fare", "15.00", "Transportation", "Yesterday"));
                sampleList.add(new ExpenseItem("Electricity Bill", "85.20", "Utilities", "3 days ago"));
                sampleList.add(new ExpenseItem("Movie Tickets", "24.00", "Entertainment", "Last week"));
                sampleList.add(new ExpenseItem("Online Shopping", "120.00", "Shopping", "Last week"));

                ExpenseAdapter adapter = new ExpenseAdapter(sampleList);
                recyclerView.setAdapter(adapter);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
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
