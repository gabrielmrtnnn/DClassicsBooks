package com.example.dclassicsbooks;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    TextView txtSignUp;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Window window = getWindow();
        txtSignUp = findViewById(R.id.txtSignUp);

        txtSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignUpActivity.class);
            startActivity(intent);
        });

        window.setNavigationBarColor(Color.WHITE);

        window.getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        );

        EditText etUsername, etPassword;
        Button btnLogin;

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // VALIDASI USERNAME
            if (username.isEmpty()) {
                etUsername.setError("Please enter your username.");
                etUsername.requestFocus();
                return;
            }

            // Username minimal 3 karakter
            if (username.length() < 3) {
                etUsername.setError("Username must contain at least 3 characters.");
                etUsername.requestFocus();
                return;
            }

            // Password kosong
            if (password.isEmpty()) {
                etPassword.setError("Please enter your password.");
                etPassword.requestFocus();
                return;
            }

            // Password minimal 8 karakter
            if (password.length() < 8) {
                etPassword.setError("Password must contain at least 8 characters.");
                etPassword.requestFocus();
                return;
            }

            // Password harus alphanumeric
            if (!password.matches("[a-zA-Z0-9]+")) {
                etPassword.setError("Password may only contain letters and numbers.");
                etPassword.requestFocus();
                return;
            }

            // SUCCESS
            SessionManager.username = username;

            Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, HomeScreen.class);
            startActivity(intent);
        });
    }
}