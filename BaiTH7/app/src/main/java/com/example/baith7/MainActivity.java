package com.example.baith7;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ArrayList<String> dsTinhThanh = new ArrayList<>();
        dsTinhThanh.add("Hà Nội");
        dsTinhThanh.add("Thành phố Hồ Chí Minh");
        dsTinhThanh.add("Đồng Nai");
        dsTinhThanh.add("Bình Thuận");
        dsTinhThanh.add("Ninh Thuận");
        dsTinhThanh.add("Khánh Hòa");

        ListView lvDanhSachTinhThanh = findViewById(R.id.lvDanhSachTinhThanh);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, dsTinhThanh);
        lvDanhSachTinhThanh.setAdapter(adapter);
    }
}
