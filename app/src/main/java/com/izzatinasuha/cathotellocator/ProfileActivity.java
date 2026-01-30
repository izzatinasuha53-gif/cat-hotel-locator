package com.izzatinasuha.cathotellocator;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ProfileActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);

        // Load saved data
        prefs = getSharedPreferences("UserProfile", MODE_PRIVATE);
        etName.setText(prefs.getString("name", "Cat Lover"));
        etEmail.setText(prefs.getString("email", "catlover@example.com"));
        etPhone.setText(prefs.getString("phone", "+60 12-345-6789"));

        // Save button
        MaterialButton btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(v -> saveProfile());

        // Edit photo button
        FloatingActionButton btnEditPhoto = findViewById(R.id.btnEditPhoto);
        btnEditPhoto.setOnClickListener(v -> {
            Toast.makeText(this, "Photo upload feature coming soon!", Toast.LENGTH_SHORT).show();
        });
    }

    private void saveProfile() {
        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();

        // Save to SharedPreferences
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("name", name);
        editor.putString("email", email);
        editor.putString("phone", phone);
        editor.apply();

        Toast.makeText(this, "✅ Profile saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}