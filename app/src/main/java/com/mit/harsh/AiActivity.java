package com.mit.harsh;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class AiActivity extends AppCompatActivity {

    private EditText queryInput;
    private Button askBtn;
    private TextView responseView;

    // 🔑 Replace with your Gemini API key
    private static final String GEMINI_API_KEY = "AIzaSyAtCVA2qU2ADgUKMfuWp859aZajTykD1mU";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai);

        queryInput = findViewById(R.id.queryInput);
        askBtn = findViewById(R.id.askBtn);
        responseView = findViewById(R.id.responseView);

        askBtn.setOnClickListener(v -> {
            String query = queryInput.getText().toString().trim();
            if (query.isEmpty()) {
                Toast.makeText(this, "Please enter your query", Toast.LENGTH_SHORT).show();
                return;
            }
            askGemini(query);
        });
    }

    private void askGemini(String query) {
        new Thread(() -> {
            try {
                OkHttpClient client = new OkHttpClient();

                MediaType mediaType = MediaType.parse("application/json");
                String json = "{\n" +
                        "  \"contents\": [{\"parts\":[{\"text\": \"" + query + "\"}]}]\n" +
                        "}";

                RequestBody body = RequestBody.create(mediaType, json);

                // ✅ Corrected endpoint (NO -latest)
                String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + GEMINI_API_KEY;

                Request request = new Request.Builder()
                        .url(url)
                        .post(body)
                        .addHeader("Content-Type", "application/json")
                        .build();

                try (Response response = client.newCall(request).execute()) {
                    if (response.isSuccessful() && response.body() != null) {
                        String res = response.body().string();
                        runOnUiThread(() -> responseView.setText(res));
                    } else {
                        runOnUiThread(() ->
                                Toast.makeText(this, "API Error " + response.code(), Toast.LENGTH_SHORT).show()
                        );
                    }
                }
            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
            }
        }).start();
    }
}
