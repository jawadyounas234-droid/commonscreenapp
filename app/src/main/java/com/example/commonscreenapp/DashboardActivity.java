
package com.example.commonscreenapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView cardHome, cardCourses, cardProfile, cardSettings;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboardactivity);

        cardHome = findViewById(R.id.cardHome);
        cardCourses = findViewById(R.id.cardCourses);
        cardProfile = findViewById(R.id.cardProfile);
        cardSettings = findViewById(R.id.cardSettings);
        btnLogout = findViewById(R.id.btnLogout);

        cardHome.setOnClickListener(v ->
                Toast.makeText(this, "Home Selected",
                        Toast.LENGTH_SHORT).show());

        cardCourses.setOnClickListener(v ->
                Toast.makeText(this, "Courses Selected",
                        Toast.LENGTH_SHORT).show());

        cardSettings.setOnClickListener(v ->
                Toast.makeText(this, "Settings Selected",
                        Toast.LENGTH_SHORT).show());

        cardProfile.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
