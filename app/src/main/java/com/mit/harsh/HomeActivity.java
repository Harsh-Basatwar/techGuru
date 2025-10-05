package com.mit.harsh;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // IMPORTANT: this must match the XML filename in res/layout (activity_home.xml)
        setContentView(R.layout.activity_home);

        // Find the AI button (must exist in activity_home.xml with id @+id/btnAi)
        Button btnAi = findViewById(R.id.btnAi);

        // Navigate to AiActivity when clicked
        btnAi.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, AiActivity.class));
        });
    }
}
