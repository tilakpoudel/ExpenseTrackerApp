package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * ApiCrudDemoActivity demonstrates Unit 7 REST API Integration and JSON Parsing (Lab 10).
 * Performs asynchronous HTTP CRUD requests (GET, POST, PUT, DELETE) using HttpURLConnection.
 */
public class ApiCrudDemoActivity extends AppCompatActivity {

    private TextView tvApiResponse;
    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_api_crud_demo);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("REST API & JSON Parsing Demo");
            }

            tvApiResponse = findViewById(R.id.tvApiResponse);

            Button btnApiGet = findViewById(R.id.btnApiGet);
            Button btnApiPost = findViewById(R.id.btnApiPost);
            Button btnApiPut = findViewById(R.id.btnApiPut);
            Button btnApiDelete = findViewById(R.id.btnApiDelete);

            if (btnApiGet != null) btnApiGet.setOnClickListener(v -> performApiRequest("GET", API_URL + "/1", null));
            if (btnApiPost != null) btnApiPost.setOnClickListener(v -> performApiRequest("POST", API_URL, "{\"title\":\"New Expense API\",\"body\":\"Lunch\",\"userId\":1}"));
            if (btnApiPut != null) btnApiPut.setOnClickListener(v -> performApiRequest("PUT", API_URL + "/1", "{\"id\":1,\"title\":\"Updated Expense\",\"body\":\"Dinner\",\"userId\":1}"));
            if (btnApiDelete != null) btnApiDelete.setOnClickListener(v -> performApiRequest("DELETE", API_URL + "/1", null));

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Executes network requests on a background thread using HttpURLConnection.
     */
    private void performApiRequest(String method, String urlString, String jsonBody) {
        tvApiResponse.setText("Executing " + method + " request to API...");

        new Thread(() -> {
            try {
                URL url = new URL(urlString);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod(method);
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                if (jsonBody != null && (method.equals("POST") || method.equals("PUT"))) {
                    conn.setDoOutput(true);
                    try (OutputStream os = conn.getOutputStream()) {
                        byte[] input = jsonBody.getBytes(StandardCharsets.UTF_8);
                        os.write(input, 0, input.length);
                    }
                }

                int responseCode = conn.getResponseCode();
                BufferedReader reader;
                if (responseCode >= 200 && responseCode < 300) {
                    reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                } else {
                    reader = new BufferedReader(new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8));
                }

                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                String finalResult = "HTTP Status: " + responseCode + "\n\nResponse Payload:\n" + response.toString();

                // Update UI on Main Thread
                runOnUiThread(() -> tvApiResponse.setText(finalResult));

            } catch (Exception e) {
                String errorMsg = "Network Error: " + e.getMessage();
                runOnUiThread(() -> tvApiResponse.setText(errorMsg));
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
