package com.example.threepageapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Statistic extends AppCompatActivity {

    private Switch switchLocation, switchNotifications, switchFavorites;
    private Button btnReset;
    private ImageView ivBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.statistic);  // ← statistic (как у тебя)

        switchLocation = findViewById(R.id.switchLocation);
        switchNotifications = findViewById(R.id.switchNotifications);
        switchFavorites = findViewById(R.id.switchFavorites);
        btnReset = findViewById(R.id.btnReset);
        ivBack = findViewById(R.id.ivBack);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        switchLocation.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String status = isChecked ? "Включено" : "Выключено";
                Toast.makeText(Statistic.this, "Местоположение: " + status, Toast.LENGTH_SHORT).show();
            }
        });

        switchNotifications.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String status = isChecked ? "Включено" : "Выключено";
                Toast.makeText(Statistic.this, "Уведомления: " + status, Toast.LENGTH_SHORT).show();
            }
        });

        switchFavorites.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String status = isChecked ? "Включено" : "Выключено";
                Toast.makeText(Statistic.this, "Любимые сорта: " + status, Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchLocation.setChecked(false);
                switchNotifications.setChecked(false);
                switchFavorites.setChecked(false);
                Toast.makeText(Statistic.this, "Настройки сброшены!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}