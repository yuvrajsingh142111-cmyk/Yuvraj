package com.example.splashscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class createaccount extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_createaccount);

        // Find Create Account button
        Button btnCreate = findViewById(R.id.button2);

        btnCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // TODO — save user details here later

                // After signup -> open front page
                Intent intent = new Intent(createaccount.this, front1.class);
                startActivity(intent);

                // Close signup screen so it can't go back
                finish();
            }
        });
    }
}

