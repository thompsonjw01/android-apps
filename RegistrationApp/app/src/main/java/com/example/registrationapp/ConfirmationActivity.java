package com.example.registrationapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView confirmationText = findViewById(R.id.confirmationText);

        // Get data from MainActivity
        String name = getIntent().getStringExtra("name");
        String event = getIntent().getStringExtra("event");

        // Display message
        String message = "Thank you, " + name + ", for registering for the " + event + ".";
        confirmationText.setText(message);
    }
}