
package com.example.commonscreenapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etForgotEmail;
    Button btnRecover;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgetpassword);

        etForgotEmail = findViewById(R.id.etForgotEmail);
        btnRecover = findViewById(R.id.btnRecover);

        btnRecover.setOnClickListener(v -> {

            String email = etForgotEmail.getText().toString().trim();

            if (email.isEmpty()) {
                etForgotEmail.setError("Enter email");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etForgotEmail.setError("Enter valid email");
                return;
            }

            SharedPreferences pref =
                    getSharedPreferences("UserData", MODE_PRIVATE);

            String savedEmail = pref.getString("email", "");

            if (email.equals(savedEmail)) {

                Toast.makeText(this,
                        "Email verified! Reset your password.",
                        Toast.LENGTH_LONG).show();

                Intent intent = new Intent(
                        ForgotPasswordActivity.this,
                        ResetPasswordActivity.class);

                startActivity(intent);

            } else {
                Toast.makeText(this,
                        "Email not registered!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
