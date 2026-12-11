package com.example.registrationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nameInput, emailInput;
    Spinner eventSpinner;
    TextView errorText;
    Button registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        eventSpinner = findViewById(R.id.eventSpinner);
        errorText = findViewById(R.id.errorText);
        registerBtn = findViewById(R.id.registerBtn);

        // Spinner setup
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.event_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        eventSpinner.setAdapter(adapter);

        // 🔹 RESTORE DATA AFTER ROTATION
        if (savedInstanceState != null) {
            nameInput.setText(savedInstanceState.getString("name"));
            emailInput.setText(savedInstanceState.getString("email"));
            eventSpinner.setSelection(savedInstanceState.getInt("event"));
        }

        // Button click
        registerBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String event = eventSpinner.getSelectedItem().toString();

            if (name.isEmpty()) {
                errorText.setText("Name cannot be empty");
                return;
            }

            if (!(email.contains("@") && (email.endsWith(".com") || email.endsWith(".edu")))) {
                errorText.setText("Invalid email format");
                return;
            }

            errorText.setText("");

            Intent intent = new Intent(MainActivity.this, ConfirmationActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("event", event);
            startActivity(intent);
        });
    }

    // 🔹 SAVE DATA BEFORE ROTATION
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString("name", nameInput.getText().toString());
        outState.putString("email", emailInput.getText().toString());
        outState.putInt("event", eventSpinner.getSelectedItemPosition());
    }
}