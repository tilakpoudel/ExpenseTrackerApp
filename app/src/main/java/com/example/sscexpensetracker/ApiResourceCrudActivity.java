package com.example.sscexpensetracker;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * ApiResourceCrudActivity demonstrates full CRUD operations against a free public REST API
 * (JSONPlaceholder) using HttpURLConnection, JSON parsing, and a RecyclerView list.
 */
public class ApiResourceCrudActivity extends AppCompatActivity {

    private RecyclerView recyclerViewApiPosts;
    private EditText etApiPostTitle, etApiPostBody;
    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_api_resource_crud);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("External Free API CRUD Demo");
            }

            etApiPostTitle = findViewById(R.id.etApiPostTitle);
            etApiPostBody = findViewById(R.id.etApiPostBody);
            Button btnApiCreatePost = findViewById(R.id.btnApiCreatePost);
            recyclerViewApiPosts = findViewById(R.id.recyclerViewApiPosts);

            if (recyclerViewApiPosts != null) {
                recyclerViewApiPosts.setLayoutManager(new LinearLayoutManager(this));
            }

            if (btnApiCreatePost != null) {
                btnApiCreatePost.setOnClickListener(v -> createRemotePost());
            }

            // Fetch initial list via GET
            fetchRemotePosts();

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * READ (GET) operation: Fetches list of posts from API.
     */
    private void fetchRemotePosts() {
        Toast.makeText(this, "Fetching posts from API...", Toast.LENGTH_SHORT).show();

        new Thread(() -> {
            try {
                URL url = new URL(API_URL);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // Parse JSON Array
                JSONArray jsonArray = new JSONArray(response.toString());
                List<ApiPostItem> postList = new ArrayList<>();
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);
                    int id = obj.getInt("id");
                    String title = obj.getString("title");
                    String body = obj.getString("body");
                    postList.add(new ApiPostItem(id, title, body));
                }

                // Update RecyclerView on UI Thread
                runOnUiThread(() -> {
                    if (recyclerViewApiPosts != null) {
                        ApiPostAdapter adapter = new ApiPostAdapter(postList);
                        adapter.setOnItemLongClickListener((item, position) -> showEditDeleteOptionsDialog(item));
                        recyclerViewApiPosts.setAdapter(adapter);
                    }
                });

            } catch (Exception e) {
                String error = "Error fetching API: " + e.getMessage();
                runOnUiThread(() -> Toast.makeText(this, error, Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    /**
     * CREATE (POST) operation: Sends new post to API.
     */
    private void createRemotePost() {
        String title = etApiPostTitle.getText().toString().trim();
        String body = etApiPostBody.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(body)) {
            Toast.makeText(this, "Please enter title and body", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                URL url = new URL(API_URL);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setDoOutput(true);

                String jsonPayload = "{\"title\":\"" + title + "\",\"body\":\"" + body + "\",\"userId\":1}";
                try (OutputStream os = conn.getOutputStream()) {
                    byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                int responseCode = conn.getResponseCode();
                runOnUiThread(() -> {
                    if (responseCode >= 200 && responseCode < 300) {
                        Toast.makeText(this, "POST Successful! Status: " + responseCode, Toast.LENGTH_SHORT).show();
                        etApiPostTitle.setText("");
                        etApiPostBody.setText("");
                        fetchRemotePosts(); // Refresh list
                    } else {
                        Toast.makeText(this, "POST Failed. Status: " + responseCode, Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void showEditDeleteOptionsDialog(ApiPostItem item) {
        String[] options = {"Edit Remote Post (PUT)", "Delete Remote Post (DELETE)"};
        new AlertDialog.Builder(this)
                .setTitle("Manage Post #" + item.getId())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        showEditDialog(item);
                    } else if (which == 1) {
                        showDeleteConfirmationDialog(item);
                    }
                })
                .show();
    }

    private void showDeleteConfirmationDialog(ApiPostItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm API Deletion")
                .setMessage("Are you sure you want to delete post #" + item.getId() + "?")
                .setPositiveButton("Delete", (dialog, which) -> deleteRemotePost(item.getId()))
                .setNegativeButton("Cancel", null)
                .show();
    }

    /**
     * DELETE operation: Sends DELETE request to API.
     */
    private void deleteRemotePost(int id) {
        new Thread(() -> {
            try {
                URL url = new URL(API_URL + "/" + id);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("DELETE");

                int responseCode = conn.getResponseCode();
                runOnUiThread(() -> {
                    if (responseCode >= 200 && responseCode < 300) {
                        Toast.makeText(this, "DELETE Successful for ID #" + id, Toast.LENGTH_SHORT).show();
                        fetchRemotePosts();
                    } else {
                        Toast.makeText(this, "DELETE Failed. Status: " + responseCode, Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    /**
     * UPDATE (PUT) operation: Sends PUT request to API.
     */
    private void showEditDialog(ApiPostItem item) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_edit_expense, null);
        EditText etTitle = dialogView.findViewById(R.id.etEditTitle);
        EditText etBody = dialogView.findViewById(R.id.etEditAmount);

        etTitle.setText(item.getTitle());
        etBody.setText(item.getBody());
        etBody.setHint("Post Body");

        new AlertDialog.Builder(this)
                .setTitle("Edit Post #" + item.getId())
                .setView(dialogView)
                .setPositiveButton("Update (PUT)", (dialog, which) -> {
                    String newTitle = etTitle.getText().toString().trim();
                    String newBody = etBody.getText().toString().trim();

                    if (!newTitle.isEmpty() && !newBody.isEmpty()) {
                        updateRemotePost(item.getId(), newTitle, newBody);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void updateRemotePost(int id, String title, String body) {
        new Thread(() -> {
            try {
                URL url = new URL(API_URL + "/" + id);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("PUT");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setDoOutput(true);

                String jsonPayload = "{\"id\":" + id + ",\"title\":\"" + title + "\",\"body\":\"" + body + "\",\"userId\":1}";
                try (OutputStream os = conn.getOutputStream()) {
                    byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                int responseCode = conn.getResponseCode();
                runOnUiThread(() -> {
                    if (responseCode >= 200 && responseCode < 300) {
                        Toast.makeText(this, "PUT Successful for ID #" + id, Toast.LENGTH_SHORT).show();
                        fetchRemotePosts();
                    } else {
                        Toast.makeText(this, "PUT Failed. Status: " + responseCode, Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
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
