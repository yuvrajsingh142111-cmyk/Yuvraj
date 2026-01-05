package com.example.splashscreen;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class HomeActivity extends AppCompatActivity {

    EditText email, password;
    Button btnLogin;
    TextView btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // link UI with Java
        email = findViewById(R.id.editTextTextEmailAddress2);
        password = findViewById(R.id.editTextTextPassword);
        btnLogin = findViewById(R.id.button);
        btnSignUp = findViewById(R.id.btnSignUp);   // <-- Create Account text

        // Login button click
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String user = email.getText().toString().trim();
                String pass = password.getText().toString().trim();

                if(user.isEmpty() || pass.isEmpty()){
                    Toast.makeText(HomeActivity.this,
                            "Please enter Email & Password",
                            Toast.LENGTH_SHORT).show();
                }
                else {
                    Intent intent = new Intent(HomeActivity.this, front1.class);
                    startActivity(intent);
                    finish();   // <-- THIS stops going back to Login
                }
            }
        });

        // Create account click
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, createaccount.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
