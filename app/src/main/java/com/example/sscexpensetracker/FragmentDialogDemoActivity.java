package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

/**
 * FragmentDialogDemoActivity demonstrates Unit 5 concepts:
 * 1. Fragments & FragmentManager (switching between Summary and Category fragments dynamically).
 * 2. Standard AlertDialog.
 * 3. Custom Dialog (inflating custom XML layout with input widgets).
 */
public class FragmentDialogDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_fragment_dialog_demo);

            // Enable Action Bar Back Return Button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Fragments & Dialogs Demo");
            }

            // Load default fragment on start
            if (savedInstanceState == null) {
                loadFragment(new SummaryFragment());
            }

            // Button 1: Load Summary Fragment
            Button btnLoadSummaryFragment = findViewById(R.id.btnLoadSummaryFragment);
            if (btnLoadSummaryFragment != null) {
                btnLoadSummaryFragment.setOnClickListener(v -> loadFragment(new SummaryFragment()));
            }

            // Button 2: Load Category Fragment
            Button btnLoadCategoryFragment = findViewById(R.id.btnLoadCategoryFragment);
            if (btnLoadCategoryFragment != null) {
                btnLoadCategoryFragment.setOnClickListener(v -> loadFragment(new CategoryFragment()));
            }

            // Button 3: Show Standard AlertDialog
            Button btnShowAlertDialog = findViewById(R.id.btnShowAlertDialog);
            if (btnShowAlertDialog != null) {
                btnShowAlertDialog.setOnClickListener(v -> showStandardAlertDialog());
            }

            // Button 4: Show Custom Dialog
            Button btnShowCustomDialog = findViewById(R.id.btnShowCustomDialog);
            if (btnShowCustomDialog != null) {
                btnShowCustomDialog.setOnClickListener(v -> showCustomDialog());
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Helper method to replace fragments dynamically using FragmentManager.
     */
    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragmentContainer, fragment);
        transaction.commit();
    }

    /**
     * Demonstrates standard AlertDialog for confirmation actions.
     */
    private void showStandardAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Deletion")
                .setMessage("Are you sure you want to delete this expense record?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Delete", (dialog, which) -> {
                    Toast.makeText(this, "Record deleted successfully!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    /**
     * Demonstrates Custom Dialog by inflating a custom XML layout with input fields.
     */
    private void showCustomDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_custom_expense, null);
        EditText etCustomDialogInput = dialogView.findViewById(R.id.etCustomDialogInput);

        new AlertDialog.Builder(this)
                .setView(dialogView)
                .setTitle("Custom Note Dialog")
                .setPositiveButton("Save", (dialog, which) -> {
                    String note = etCustomDialogInput.getText().toString().trim();
                    Toast.makeText(this, "Custom Note Saved: " + note, Toast.LENGTH_SHORT).show();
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
