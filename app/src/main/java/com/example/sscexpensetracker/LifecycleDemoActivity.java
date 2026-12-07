package com.example.sscexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * LifecycleDemoActivity demonstrates Unit 4 & 5 concepts:
 * 1. Activity Lifecycle callbacks (onCreate, onStart, onResume, onPause, onStop, onDestroy).
 * 2. Explicit Intents for passing data (putExtra).
 * 3. Getting results back using ActivityResultLauncher.
 */
public class LifecycleDemoActivity extends AppCompatActivity {

    private static final String TAG = "LifecycleDemo";
    private TextView tvLifecycleLog;
    private EditText etIntentData;
    private StringBuilder lifecycleLogBuilder;
    private ActivityResultLauncher<Intent> resultLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lifecycle_demo);

        // Enable Action Bar Back Return Button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Activity Lifecycle & Intents");
        }

        tvLifecycleLog = findViewById(R.id.tvLifecycleLog);
        etIntentData = findViewById(R.id.etIntentData);
        Button btnPassIntentData = findViewById(R.id.btnPassIntentData);

        lifecycleLogBuilder = new StringBuilder();
        appendLog("onCreate: Activity created");

        // Register ActivityResultLauncher to handle returning results from LifecycleResultActivity
        resultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        String feedback = result.getData().getStringExtra("RESULT_FEEDBACK");
                        Toast.makeText(this, "Result Received: " + feedback, Toast.LENGTH_LONG).show();
                        appendLog("Result received: " + feedback);
                    }
                }
        );

        // Button click to send data via Explicit Intent
        if (btnPassIntentData != null) {
            btnPassIntentData.setOnClickListener(v -> {
                String inputData = etIntentData.getText().toString().trim();
                if (inputData.isEmpty()) {
                    inputData = "Default Expense Item: Coffee ($5.00)";
                }

                // Create Explicit Intent to launch LifecycleResultActivity
                Intent intent = new Intent(LifecycleDemoActivity.this, LifecycleResultActivity.class);
                intent.putExtra("EXTRA_MESSAGE", inputData);
                
                // Launch activity expecting result
                resultLauncher.launch(intent);
            });
        }
    }

    private void appendLog(String message) {
        Log.d(TAG, message);
        if (lifecycleLogBuilder != null && tvLifecycleLog != null) {
            lifecycleLogBuilder.append("• ").append(message).append("\n");
            tvLifecycleLog.setText(lifecycleLogBuilder.toString());
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        appendLog("onStart: Activity visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        appendLog("onResume: Activity interactive");
    }

    @Override
    protected void onPause() {
        super.onPause();
        appendLog("onPause: Activity losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();
        appendLog("onStop: Activity hidden");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Activity destroyed");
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
