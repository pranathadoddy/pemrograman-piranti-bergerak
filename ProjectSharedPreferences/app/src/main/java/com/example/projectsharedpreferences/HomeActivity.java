package com.example.projectsharedpreferences;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    private TextView textViewLoggedInUser;
    private SharedPrefManager sharedPrefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        sharedPrefManager = SharedPrefManager.getInstance(this);

        textViewLoggedInUser = findViewById(R.id.text_view_logged_in_user);
        String name = sharedPrefManager.getName();

        textViewLoggedInUser.setText(name);
    }
}