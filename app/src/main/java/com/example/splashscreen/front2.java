package com.example.splashscreen;

import android.os.Bundle;
import android.widget.ImageButton;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class front2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_front2);

        ImageButton cartshop = findViewById(R.id.cartshop);

        cartshop.setOnClickListener(v -> {
            Intent intent = new Intent(front2.this, shopcartf4.class);
            startActivity(intent);
        });
    }
}
