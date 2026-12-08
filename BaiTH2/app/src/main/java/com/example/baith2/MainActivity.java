package com.example.baith2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void tinhKQ(View v) {
        EditText nhapSo1 = findViewById(R.id.so1);
        EditText nhapSo2 = findViewById(R.id.so2);
        EditText kq = findViewById(R.id.kq);

        int so1 = Integer.parseInt(nhapSo1.getText().toString());
        int so2 = Integer.parseInt(nhapSo2.getText().toString());

        kq.setText(String.valueOf(so1 + so2));
    }
}