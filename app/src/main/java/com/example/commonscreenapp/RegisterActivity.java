
package com.example.commonscreenapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etRegEmail, etRegPassword, etConfirmPassword;
    Button btnCreateAccount, btnBackLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registeractivity);

        etName = findViewById(R.id.etName);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        btnBackLogin = findViewById(R.id.btnBackLogin);

        btnCreateAccount.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etRegEmail.getText().toString().trim();
            String password = etRegPassword.getText().toString();
            String confirm = etConfirmPassword.getText().toString();

            if (name.isEmpty() || email.isEmpty()
                    || password.isEmpty() || confirm.isEmpty()) {

                Toast.makeText(this, "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                etRegEmail.setError("Enter a valid email");

            } else if (password.length() < 6) {

                etRegPassword.setError("Minimum 6 characters required");

            } else if (!password.equals(confirm)) {

                etConfirmPassword.setError("Passwords do not match");

            } else {

                SharedPreferences pref = getSharedPreferences(
                        "UserData", MODE_PRIVATE);

                pref.edit()
                        .putString("name", name)
                        .putString("email", email)
                        .putString("password", password)
                        .apply();

                Toast.makeText(this, "Registration Successful!",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(
                        RegisterActivity.this,
                        LoginActivity.class));

                finish();
            }
        });

        btnBackLogin.setOnClickListener(v -> finish());
    }
}
