package com.papaalegredoriadelarosa.arellano_orderingsystem;

import android.content.Intent;

import android.os.Bundle;

import android.widget.Button;

import android.widget.ImageView;

import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_order_summary);

        ImageView imgProduct = findViewById(R.id.imgProduct);

        TextView txtItem = findViewById(R.id.txtItem);

        TextView txtPrice = findViewById(R.id.txtPrice);

        TextView txtCustomer = findViewById(R.id.txtCustomer);

        Button btnShare = findViewById(R.id.btnShare);

        // Lab obj 3: get the order data using the same keys we sent

        String item = getIntent().getStringExtra("item");

        double price = getIntent().getDoubleExtra("price", 0);

        int image = getIntent().getIntExtra("image", 0);

        String username = getIntent().getStringExtra("username");

        // Lab obj 5: fallbacks for missing extras

        if (item == null) item = "No item";

        if (username == null || username.isEmpty()) username = "Guest";

        if (image != 0) {

            imgProduct.setImageResource(image);

        }

        txtItem.setText(item);

        txtPrice.setText(String.format("Price: ₱%,.2f", price));

        txtCustomer.setText("Customer: " + username);

        final String shareItem = item;

        final double sharePrice = price;

        final String shareUser = username;

        // Lab obj 4: implicit intent sharing the ACTUAL selected item

        btnShare.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");

            share.putExtra(Intent.EXTRA_TEXT,

                    "My order: " + shareItem

                            + String.format(" (₱%,.2f)", sharePrice)

                            + "\nCustomer: " + shareUser);

            startActivity(Intent.createChooser(share, "Share Order"));

        });

    }

}
