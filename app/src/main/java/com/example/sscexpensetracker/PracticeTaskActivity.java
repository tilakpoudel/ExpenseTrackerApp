package com.example.sscexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * PracticeTaskActivity displays practical exercises, coding tasks, and helpful hints
 * for students to practice each syllabus unit.
 */
public class PracticeTaskActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_practice_task);

            // Enable Action Bar Back Return Button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Practice Exercise & Hints");
            }

            TextView tvPracticeUnitTitle = findViewById(R.id.tvPracticeUnitTitle);
            TextView tvPracticeTaskDesc = findViewById(R.id.tvPracticeTaskDesc);
            TextView tvPracticeHints = findViewById(R.id.tvPracticeHints);

            // Receive Intent extras passed from LabWorks
            Intent intent = getIntent();
            if (intent != null) {
                String unitTitle = intent.getStringExtra("EXTRA_UNIT_TITLE");
                String taskDesc = intent.getStringExtra("EXTRA_TASK_DESC");
                String hints = intent.getStringExtra("EXTRA_HINTS");

                if (unitTitle != null && tvPracticeUnitTitle != null) {
                    tvPracticeUnitTitle.setText(unitTitle);
                }
                if (taskDesc != null && tvPracticeTaskDesc != null) {
                    tvPracticeTaskDesc.setText(taskDesc);
                }
                if (hints != null && tvPracticeHints != null) {
                    tvPracticeHints.setText(hints);
                }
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
