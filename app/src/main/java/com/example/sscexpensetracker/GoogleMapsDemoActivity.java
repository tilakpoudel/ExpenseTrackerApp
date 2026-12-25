package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * GoogleMapsDemoActivity demonstrates Unit 7 Google Maps Integration (Lab 10).
 * Displays an array of store locations and expense details that would appear as map markers.
 */
public class GoogleMapsDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_google_maps_demo);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Google Maps Geotagged Expenses");
            }

            RecyclerView recyclerViewStoreLocations = findViewById(R.id.recyclerViewStoreLocations);
            if (recyclerViewStoreLocations != null) {
                recyclerViewStoreLocations.setLayoutManager(new LinearLayoutManager(this));

                // Create array of store location data with expense details
                List<StoreExpenseLocation> storeList = new ArrayList<>();
                storeList.add(new StoreExpenseLocation("Bhatbhateni Supermarket", 1250.00, "Shopping", 27.7172, 85.3240, "Today"));
                storeList.add(new StoreExpenseLocation("Himalayan Java Coffee", 350.00, "Food & Dining", 27.7120, 85.3130, "Yesterday"));
                storeList.add(new StoreExpenseLocation("Total Gas Station", 800.00, "Transportation", 27.6915, 85.3242, "2 days ago"));
                storeList.add(new StoreExpenseLocation("City Center Cinema", 600.00, "Entertainment", 27.7058, 85.3195, "3 days ago"));
                storeList.add(new StoreExpenseLocation("City Pharmacy", 450.00, "Utilities", 27.7150, 85.3100, "Last week"));

                // Map store locations to ExpenseItem for display in adapter
                List<ExpenseItem> expenseItems = new ArrayList<>();
                for (StoreExpenseLocation loc : storeList) {
                    String info = loc.getStoreName() + " (Lat: " + loc.getLatitude() + ", Lng: " + loc.getLongitude() + ")";
                    expenseItems.add(new ExpenseItem(info, String.valueOf(loc.getAmount()), loc.getCategory(), loc.getDate()));
                }

                ExpenseAdapter adapter = new ExpenseAdapter(expenseItems);
                // When tapped, simulate clicking a Google Maps Marker
                adapter.setOnItemLongClickListener((item, position) -> {
                    StoreExpenseLocation loc = storeList.get(position);
                    showMapMarkerDetailsDialog(loc);
                });

                recyclerViewStoreLocations.setAdapter(adapter);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Simulates clicking a Google Map marker pin, displaying expense details.
     */
    private void showMapMarkerDetailsDialog(StoreExpenseLocation loc) {
        String details = "📍 Store: " + loc.getStoreName() + "\n" +
                "💰 Amount: $" + loc.getAmount() + "\n" +
                "🏷️ Category: " + loc.getCategory() + "\n" +
                "🌐 Coordinates: (" + loc.getLatitude() + ", " + loc.getLongitude() + ")\n" +
                "📅 Date: " + loc.getDate() + "\n\n" +
                "(In Google Maps SDK, this is triggered via GoogleMap.setOnMarkerClickListener)";

        new AlertDialog.Builder(this)
                .setTitle("Map Marker Details")
                .setMessage(details)
                .setPositiveButton("OK", null)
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
