package com.example.baith5_6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtSo1;
    private EditText edtSo2;
    private TextView txtKetQua;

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

        edtSo1 = findViewById(R.id.edtSo1);
        edtSo2 = findViewById(R.id.edtSo2);
        txtKetQua = findViewById(R.id.txtKetQua);

        findViewById(R.id.btnCong).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tinh('+');
            }
        });
        findViewById(R.id.btnTru).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tinh('-');
            }
        });
        findViewById(R.id.btnNhan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tinh('*');
            }
        });
        findViewById(R.id.btnChia).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tinh('/');
            }
        });

        findViewById(R.id.btnMoTinhTong).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, TinhTongActivity.class)));
    }

    private void tinh(char phepTinh) {
        txtKetQua.setText("");
        Integer so1 = docSo(edtSo1);
        if (so1 == null) {
            return;
        }
        Integer so2 = docSo(edtSo2);
        if (so2 == null) {
            return;
        }
        int ketQua;
        switch (phepTinh) {
            case '+':
                ketQua = so1 + so2;
                break;
            case '-':
                ketQua = so1 - so2;
                break;
            case '*':
                ketQua = so1 * so2;
                break;
            case '/':
                if (so2 == 0) {
                    edtSo2.setError(getString(R.string.khong_chia_cho_0));
                    return;
                }
                ketQua = so1 / so2;
                break;
            default:
                return;
        }
        txtKetQua.setText(String.valueOf(ketQua));
    }

    private Integer docSo(EditText oNhap) {
        try {
            return Integer.parseInt(oNhap.getText().toString().trim());
        } catch (NumberFormatException e) {
            oNhap.setError(getString(R.string.nhap_so_nguyen));
            return null;
        }
    }
}
