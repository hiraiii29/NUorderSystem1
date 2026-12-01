package com.papaalegredoriadelarosa.arellano_orderingsystem;

import android.content.Intent;

import android.os.Bundle;

import android.view.View;

import android.widget.Button;

import android.widget.RadioButton;

import android.widget.TextView;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    // Product data: same order in every array

    String[] names = {"Air Force 1", "Luka 5", "LeBron 20", "Anta Kai 1"};

    double[] prices = {5495, 6995, 9995, 7995};

    int[] images = {R.drawable.af1, R.drawable.luka5,

            R.drawable.lebron20, R.drawable.anta_kai1};

    int[] rowIds = {R.id.rowAf1, R.id.rowLuka, R.id.rowLebron, R.id.rowAnta};

    int[] radioIds = {R.id.rbAf1, R.id.rbLuka, R.id.rbLebron, R.id.rbAnta};

    RadioButton[] radios = new RadioButton[4];

    int selected = -1; // -1 means nothing picked yet

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);

        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        // Lab obj 3: receive the username

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {

            username = "Guest"; // Lab obj 5: missing extras

        }

        txtWelcome.setText("Welcome, " + username + "!");

        final String customer = username;

        // Tap a row -> check its radio, uncheck the others

        for (int i = 0; i < 4; i++) {

            View row = findViewById(rowIds[i]);

            radios[i] = findViewById(radioIds[i]);

            final int index = i;

            row.setOnClickListener(v -> {

                selected = index;

                for (int j = 0; j < 4; j++) {

                    radios[j].setChecked(j == index);

                }

            });

        }

        btnViewOrder.setOnClickListener(v -> {

            if (selected == -1) {

                Toast.makeText(this, "Please choose a shoe first", Toast.LENGTH_SHORT).show();

                return;

            }

            // Lab obj 2 + 3: explicit intent carrying the order + picture

            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);

            intent.putExtra("item", names[selected]);

            intent.putExtra("price", prices[selected]);

            intent.putExtra("image", images[selected]); // the drawable's ID number

            intent.putExtra("username", customer);

            startActivity(intent);

        });

    }

}
