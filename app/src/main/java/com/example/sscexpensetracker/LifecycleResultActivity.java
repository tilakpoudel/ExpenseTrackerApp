package com.example.sscexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * LifecycleResultActivity receives data passed via Intent extras and returns a result back
 * to LifecycleDemoActivity.
 */
public class LifecycleResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lifecycle_result);

        // Enable Action Bar Back Return Button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Intent Result Screen");
        }

        TextView tvReceivedData = findViewById(R.id.tvReceivedData);
        Button btnReturnResult = findViewById(R.id.btnReturnResult);

        // Receive Intent extra data passed from LifecycleDemoActivity
        Intent incomingIntent = getIntent();
        if (incomingIntent != null && incomingIntent.hasExtra("EXTRA_MESSAGE")) {
            String message = incomingIntent.getStringExtra("EXTRA_MESSAGE");
            if (tvReceivedData != null) {
                tvReceivedData.setText("Received Data:\n\"" + message + "\"");
            }
        }

        // Return result back to calling Activity
        if (btnReturnResult != null) {
            btnReturnResult.setOnClickListener(v -> {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("RESULT_FEEDBACK", "Processed successfully!");
                setResult(RESULT_OK, resultIntent);
                finish(); // Close activity and return
            });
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
