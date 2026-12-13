package com.example.baith5_6;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class TinhTongActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_tinh_tong);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void xuLyCong(View v) {
        EditText edtA = findViewById(R.id.edtA);
        EditText edtB = findViewById(R.id.edtB);
        TextView txtKetQua = findViewById(R.id.txtKetQua);
        txtKetQua.setText("");

        int a;
        int b;
        try {
            a = Integer.parseInt(edtA.getText().toString().trim());
        } catch (NumberFormatException e) {
            edtA.setError(getString(R.string.nhap_so_nguyen));
            return;
        }
        try {
            b = Integer.parseInt(edtB.getText().toString().trim());
        } catch (NumberFormatException e) {
            edtB.setError(getString(R.string.nhap_so_nguyen));
            return;
        }

        int tong = a + b;
        txtKetQua.setText(String.valueOf(tong));
    }
}
