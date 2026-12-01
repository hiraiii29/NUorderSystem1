package com.papaalegredoriadelarosa.arellano_orderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    EditText etUsername, etPassword;
    Button btnLogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString();
            // Lab obj 1: login validation
            if (username.equals("student") && password.equals("12345")) {
                // Lab obj 2: explicit intent to DashboardActivity
                Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                // Lab obj 3: pass the username (never the password)
                intent.putExtra("username", username);
                startActivity(intent);
            } else {
                // Invalid or empty credentials stay on the login screen
                Toast.makeText(this, "Invalid username or password!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}