package com.example.sscexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * LabWorks Activity displays unit-wise lab works, concepts, and practice tasks
 * for CACS351 Mobile Programming.
 */
public class LabWorks extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_lab_works);

            // Enable Action Bar Back Return Button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("CACS351 Lab Works");
            }

            // Unit 2 CTA
            Button btnOpenUnit2 = findViewById(R.id.btnOpenUnit2);
            if (btnOpenUnit2 != null) {
                btnOpenUnit2.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
            }
            Button btnPracticeUnit2 = findViewById(R.id.btnPracticeUnit2);
            if (btnPracticeUnit2 != null) {
                btnPracticeUnit2.setOnClickListener(v -> openPractice("Unit 2: Android Platform & UI Basics",
                        "Task: Create a custom welcome screen for the expense tracker featuring your name and student ID using ConstraintLayout and externalized string resources.",
                        "Hint 1: Use ConstraintLayout to constrain views relative to parent.\nHint 2: Store text inside res/values/strings.xml."));
            }

            // Unit 3 CTA
            Button btnOpenUnit3 = findViewById(R.id.btnOpenUnit3);
            if (btnOpenUnit3 != null) {
                btnOpenUnit3.setOnClickListener(v -> startActivity(new Intent(this, AddExpenseActivity.class)));
            }
            Button btnPracticeUnit3 = findViewById(R.id.btnPracticeUnit3);
            if (btnPracticeUnit3 != null) {
                btnPracticeUnit3.setOnClickListener(v -> openPractice("Unit 3: Layouts, Widgets & Event Handling",
                        "Task: Build an Add Expense form with EditText inputs, Category Spinner, RadioGroup for payment method, and input validation handling empty fields.",
                        "Hint 1: Use TextUtils.isEmpty() to validate inputs.\nHint 2: Use ArrayAdapter with android.R.layout.simple_spinner_item for Spinners."));
            }

            // Unit 4 CTA
            Button btnOpenUnit4 = findViewById(R.id.btnOpenUnit4);
            if (btnOpenUnit4 != null) {
                btnOpenUnit4.setOnClickListener(v -> startActivity(new Intent(this, LifecycleDemoActivity.class)));
            }
            Button btnPracticeUnit4 = findViewById(R.id.btnPracticeUnit4);
            if (btnPracticeUnit4 != null) {
                btnPracticeUnit4.setOnClickListener(v -> openPractice("Unit 4: Activity Lifecycle & Intents",
                        "Task: Implement a multi-activity flow where entering an expense in Activity A passes data via Intent extras to Activity B, returning result data.",
                        "Hint 1: Use intent.putExtra(\"KEY\", value) to pass data.\nHint 2: Use registerForActivityResult() to handle return results."));
            }

            // Unit 5 CTA: Fragments Demo
            Button btnOpenUnit5 = findViewById(R.id.btnOpenUnit5);
            if (btnOpenUnit5 != null) {
                btnOpenUnit5.setOnClickListener(v -> startActivity(new Intent(this, FragmentDialogDemoActivity.class)));
            }

            // Unit 5 CTA: Menus Demo
            Button btnOpenMenuDemo = findViewById(R.id.btnOpenMenuDemo);
            if (btnOpenMenuDemo != null) {
                btnOpenMenuDemo.setOnClickListener(v -> startActivity(new Intent(this, MenuDemoActivity.class)));
            }

            Button btnPracticeUnit5 = findViewById(R.id.btnPracticeUnit5);
            if (btnPracticeUnit5 != null) {
                btnPracticeUnit5.setOnClickListener(v -> openPractice("Unit 5: Fragments & Dialogs",
                        "Task: Create a dashboard with tabbed Fragments using FragmentManager and implement both an AlertDialog and a Custom Dialog with an EditText.",
                        "Hint 1: Use FragmentTransaction.replace() to switch fragments.\nHint 2: Inflate custom XML layouts using LayoutInflater for custom dialogs."));
            }

            // Unit 6 CTA: RecyclerView Demo
            Button btnOpenUnit6 = findViewById(R.id.btnOpenUnit6);
            if (btnOpenUnit6 != null) {
                btnOpenUnit6.setOnClickListener(v -> startActivity(new Intent(this, RecyclerViewDemoActivity.class)));
            }
            Button btnPracticeUnit6 = findViewById(R.id.btnPracticeUnit6);
            if (btnPracticeUnit6 != null) {
                btnPracticeUnit6.setOnClickListener(v -> openPractice("Unit 6: Lists, Adapters & RecyclerView",
                        "Task: Build a RecyclerView adapter and ViewHolder displaying a list of saved expense items inside CardViews.",
                        "Hint 1: Extend RecyclerView.Adapter<ViewHolder>.\nHint 2: Always set a LayoutManager on your RecyclerView."));
            }

            // Unit 7 CTA: SQLite CRUD Demo
            Button btnOpenUnit7 = findViewById(R.id.btnOpenUnit7);
            if (btnOpenUnit7 != null) {
                btnOpenUnit7.setOnClickListener(v -> startActivity(new Intent(this, SQLiteCrudDemoActivity.class)));
            }

            // Unit 7 CTA: API & JSON Demo
            Button btnOpenApiDemo = findViewById(R.id.btnOpenApiDemo);
            if (btnOpenApiDemo != null) {
                btnOpenApiDemo.setOnClickListener(v -> startActivity(new Intent(this, ApiCrudDemoActivity.class)));
            }

            // Unit 7 CTA: API Resource CRUD Demo
            Button btnOpenApiCrud = findViewById(R.id.btnOpenApiCrud);
            if (btnOpenApiCrud != null) {
                btnOpenApiCrud.setOnClickListener(v -> startActivity(new Intent(this, ApiResourceCrudActivity.class)));
            }

            // Unit 7 CTA: Google Maps Demo
            Button btnOpenGoogleMaps = findViewById(R.id.btnOpenGoogleMaps);
            if (btnOpenGoogleMaps != null) {
                btnOpenGoogleMaps.setOnClickListener(v -> startActivity(new Intent(this, GoogleMapsDemoActivity.class)));
            }

            Button btnPracticeUnit7 = findViewById(R.id.btnPracticeUnit7);
            if (btnPracticeUnit7 != null) {
                btnPracticeUnit7.setOnClickListener(v -> openPractice("Unit 7: Database, API & Publishing",
                        "Task: Implement SQLiteOpenHelper for CRUD operations (Insert/Read) and parse a JSON response using JSONObject.",
                        "Hint 1: Extend SQLiteOpenHelper and override onCreate/onUpgrade.\nHint 2: Use try-catch blocks when parsing JSON strings."));
            }

            // Button to navigate to Projects Activity
            Button btnGoToProjects = findViewById(R.id.btnGoToProjects);
            if (btnGoToProjects != null) {
                btnGoToProjects.setOnClickListener(v -> startActivity(new Intent(this, ProjectsActivity.class)));
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void openPractice(String unitTitle, String taskDesc, String hints) {
        Intent intent = new Intent(LabWorks.this, PracticeTaskActivity.class);
        intent.putExtra("EXTRA_UNIT_TITLE", unitTitle);
        intent.putExtra("EXTRA_TASK_DESC", taskDesc);
        intent.putExtra("EXTRA_HINTS", hints);
        startActivity(intent);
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
