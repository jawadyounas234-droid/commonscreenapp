
package com.example.commonscreenapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView txtProfileName, txtProfileEmail;
    Button btnProfileLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profileactivity);

        txtProfileName = findViewById(R.id.txtProfileName);
        txtProfileEmail = findViewById(R.id.txtProfileEmail);
        btnProfileLogout = findViewById(R.id.btnProfileLogout);

        SharedPreferences pref =
                getSharedPreferences("UserData", MODE_PRIVATE);

        String name = pref.getString("name", "User Name");
        String email = pref.getString("email", "user@gmail.com");

        txtProfileName.setText(name);
        txtProfileEmail.setText(email);

        btnProfileLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_NEW_TASK);

            startActivity(intent);
            finish();
        });
    }
}
