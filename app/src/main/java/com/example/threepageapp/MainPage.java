package com.example.threepageapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import android.os.Environment;
import android.content.pm.PackageManager;
import android.Manifest;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainPage extends AppCompatActivity {

    private TextView tvGreeting;
    private Button btnCall, btnExit, btnSnapshot;
    private ImageView ivSettings;
    private DatabaseHelper dbHelper;
    private static final int REQUEST_CAMERA = 1;
    private static final int REQUEST_CALL = 2;
    private static final int REQUEST_CAMERA_PERMISSION = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainpage);

        dbHelper = new DatabaseHelper(this);

        tvGreeting = findViewById(R.id.tvGreeting);
        btnCall = findViewById(R.id.btnCall);
        btnExit = findViewById(R.id.btnExit);
        btnSnapshot = findViewById(R.id.btnSnapshot);
        ivSettings = findViewById(R.id.ivSettings);

        String username = dbHelper.getUserLogin();
        tvGreeting.setText("Здравствуйте, " + username + "!");

        // КНОПКА ЗВОНОК — открывает телефон
        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Проверяем разрешение на звонок
                if (ContextCompat.checkSelfPermission(MainPage.this, Manifest.permission.CALL_PHONE)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(MainPage.this,
                            new String[]{Manifest.permission.CALL_PHONE}, REQUEST_CALL);
                    return;
                }
                // Открываем набор номера (номер 1234567890 можно поменять)
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:1234567890"));
                startActivity(intent);
            }
        });

        // КНОПКА ВЫЙТИ
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainPage.this, AuthService.class);
                startActivity(intent);
                finish();
            }
        });

        // КНОПКА СНИМОК — открывает камеру
        btnSnapshot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Проверяем разрешение на камеру
                if (ContextCompat.checkSelfPermission(MainPage.this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(MainPage.this,
                            new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    return;
                }
                // Открываем камеру
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivityForResult(intent, REQUEST_CAMERA);
                } else {
                    Toast.makeText(MainPage.this, "Камера не найдена!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // ШЕСТЕРЁНКА — открывает статистику
        ivSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainPage.this, Statistic.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CALL) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Разрешение получено, открываем телефон
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:1234567890"));
                startActivity(intent);
            } else {
                Toast.makeText(this, "Нет разрешения на звонок!", Toast.LENGTH_SHORT).show();
            }
        }
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Разрешение получено, открываем камеру
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivityForResult(intent, REQUEST_CAMERA);
                }
            } else {
                Toast.makeText(this, "Нет разрешения на камеру!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}