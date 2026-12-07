package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MenuDemoActivity demonstrates Unit 5 Menu functionalities:
 * 1. Options Menu (Action bar menu items).
 * 2. Context Menu (Long-press trigger menu).
 * 3. Popup Menu (Floating anchor menu).
 */
public class MenuDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_menu_demo);

            // Enable Action Bar Back Return Button
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Menus Demo (Options, Context, Popup)");
            }

            // Register View for Context Menu (Long-press)
            View cardContextMenuTarget = findViewById(R.id.cardContextMenuTarget);
            if (cardContextMenuTarget != null) {
                registerForContextMenu(cardContextMenuTarget);
            }

            // Button to show Popup Menu
            Button btnShowPopupMenu = findViewById(R.id.btnShowPopupMenu);
            if (btnShowPopupMenu != null) {
                btnShowPopupMenu.setOnClickListener(this::showPopupMenu);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate Options Menu in Action Bar
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Handle Options Menu clicks
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else {
            Toast.makeText(this, "Options Menu Selected: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        }
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Expense Actions");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        // Handle Context Menu clicks
        Toast.makeText(this, "Context Menu Selected: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return super.onContextItemSelected(item);
    }

    /**
     * Displays a floating Popup Menu anchored to the clicked view.
     */
    private void showPopupMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(item -> {
            Toast.makeText(this, "Popup Menu Selected: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });
        popupMenu.show();
    }
}
