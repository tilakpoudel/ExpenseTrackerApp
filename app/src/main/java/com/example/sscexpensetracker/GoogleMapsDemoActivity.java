package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;

/**
 * GoogleMapsDemoActivity demonstrates Unit 7 Google Maps Integration (Lab 10).
 * Renders an interactive Google Map with store location markers and expense details.
 */
public class GoogleMapsDemoActivity extends AppCompatActivity implements OnMapReadyCallback {

    private List<StoreExpenseLocation> storeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_google_maps_demo);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Google Maps Geotagged Expenses");
            }

            // Initialize store locations dataset
            storeList = new ArrayList<>();
            storeList.add(new StoreExpenseLocation("Bhatbhateni Supermarket", 1250.00, "Shopping", 27.7172, 85.3240, "Today"));
            storeList.add(new StoreExpenseLocation("Himalayan Java Coffee", 350.00, "Food & Dining", 27.7120, 85.3130, "Yesterday"));
            storeList.add(new StoreExpenseLocation("Total Gas Station", 800.00, "Transportation", 27.6915, 85.3242, "2 days ago"));
            storeList.add(new StoreExpenseLocation("City Center Cinema", 600.00, "Entertainment", 27.7058, 85.3195, "3 days ago"));
            storeList.add(new StoreExpenseLocation("City Pharmacy", 450.00, "Utilities", 27.7150, 85.3100, "Last week"));

            // Obtain SupportMapFragment and get notified when map is ready
            SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.mapFragment);
            if (mapFragment != null) {
                mapFragment.getMapAsync(this);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing map: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        // Add markers for each store location
        LatLng centerLocation = new LatLng(27.7172, 85.3240); // Kathmandu center
        for (StoreExpenseLocation loc : storeList) {
            LatLng pos = new LatLng(loc.getLatitude(), loc.getLongitude());
            googleMap.addMarker(new MarkerOptions()
                    .position(pos)
                    .title(loc.getStoreName())
                    .snippet("Amount: $" + loc.getAmount() + " (" + loc.getCategory() + ")"));
        }

        // Move camera to center location with zoom
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(centerLocation, 13.0f));

        // Set marker click listener to show detailed dialog
        googleMap.setOnMarkerClickListener(marker -> {
            String title = marker.getTitle();
            String snippet = marker.getSnippet();

            new AlertDialog.Builder(GoogleMapsDemoActivity.this)
                    .setTitle("📍 " + title)
                    .setMessage("Expense Details:\n" + snippet)
                    .setPositiveButton("OK", null)
                    .show();
            return false;
        });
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
