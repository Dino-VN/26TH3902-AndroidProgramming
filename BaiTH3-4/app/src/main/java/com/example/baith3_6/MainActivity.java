package com.example.baith3_6;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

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

    public void Cong(View v) {
        EditText edtSo1 = findViewById(R.id.edtSo1);
        EditText edtSo2 = findViewById(R.id.edtSo2);
        EditText edtKQ = findViewById(R.id.edtKQ);

        int so1 = Integer.parseInt(edtSo1.getText().toString());
        int so2 = Integer.parseInt(edtSo2.getText().toString());

        int tong = so1 + so2;

        edtKQ.setText(String.valueOf(tong));
    }

    public void Tru(View v) {
        EditText edtSo1 = findViewById(R.id.edtSo1);
        EditText edtSo2 = findViewById(R.id.edtSo2);
        EditText edtKQ = findViewById(R.id.edtKQ);

        int so1 = Integer.parseInt(edtSo1.getText().toString());
        int so2 = Integer.parseInt(edtSo2.getText().toString());

        int tong = so1 - so2;

        edtKQ.setText(String.valueOf(tong));
    }
    public void Nhan(View v) {
        EditText edtSo1 = findViewById(R.id.edtSo1);
        EditText edtSo2 = findViewById(R.id.edtSo2);
        EditText edtKQ = findViewById(R.id.edtKQ);

        int so1 = Integer.parseInt(edtSo1.getText().toString());
        int so2 = Integer.parseInt(edtSo2.getText().toString());

        int tong = so1 * so2;

        edtKQ.setText(String.valueOf(tong));
    }
    public void Chia(View v) {
        EditText edtSo1 = findViewById(R.id.edtSo1);
        EditText edtSo2 = findViewById(R.id.edtSo2);
        EditText edtKQ = findViewById(R.id.edtKQ);

        int so1 = Integer.parseInt(edtSo1.getText().toString());
        int so2 = Integer.parseInt(edtSo2.getText().toString());

        int tong = so1 / so2;

        edtKQ.setText(String.valueOf(tong));
    }
}