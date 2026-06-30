package com.example.threepageapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainPage extends AppCompatActivity {

    private TextView tvGreeting;
    private Button btnCall, btnExit, btnSnapshot;
    private ImageView ivSettings;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainpage);  // ← mainpage (как у тебя)

        dbHelper = new DatabaseHelper(this);

        tvGreeting = findViewById(R.id.tvGreeting);
        btnCall = findViewById(R.id.btnCall);
        btnExit = findViewById(R.id.btnExit);
        btnSnapshot = findViewById(R.id.btnSnapshot);
        ivSettings = findViewById(R.id.ivSettings);

        String username = dbHelper.getUserLogin();
        tvGreeting.setText("Здравствуйте, " + username + "!");

        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Тут будет звонок
            }
        });

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainPage.this, AuthService.class);
                startActivity(intent);
                finish();
            }
        });

        btnSnapshot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Тут будет снимок
            }
        });

        ivSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainPage.this, Statistic.class);
                startActivity(intent);
            }
        });
    }
}