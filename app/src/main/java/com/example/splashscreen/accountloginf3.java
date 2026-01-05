package com.example.splashscreen;

import android.content.Intent;   // <-- ADD THIS
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;   // <-- ADD THIS
import androidx.appcompat.app.AppCompatActivity;

public class accountloginf3 extends AppCompatActivity {

    ImageView homeicon;   // <-- DECLARE IT

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accountloginf3);

        homeicon = findViewById(R.id.homeicon);   // <-- CONNECT TO XML ID

        homeicon.setOnClickListener(v -> {
            Intent intent = new Intent(accountloginf3.this, front1.class);
            startActivity(intent);
        });

        ImageButton cartBtn = findViewById(R.id.imageButton6);
        cartBtn.setOnClickListener(v -> {
            Intent intent = new Intent(accountloginf3.this, shopcartf4.class);
            startActivity(intent);
        });
    }
}
