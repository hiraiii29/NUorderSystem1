package com.papaalegredoriadelarosa.arellano_orderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText edtName = findViewById(R.id.edtName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContact = findViewById(R.id.edtContact);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirm = edtConfirmPassword.getText().toString();

            if (name.isEmpty()
                    || address.isEmpty()
                    || !Patterns.EMAIL_ADDRESS.matcher(email).matches()
                    || !contact.matches("09[0-9]{9}")
                    || password.length() < 6
                    || !password.equals(confirm)) {
                Toast.makeText(this, "Check all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Bundle b = new Bundle();
            b.putString("name", name);
            b.putString("address", address);
            b.putString("email", email);
            b.putString("contact", contact);

            Intent i = new Intent(RegisterActivity.this, ProfileActivity.class);
            i.putExtras(b);
            startActivity(i);
        });
    }
}