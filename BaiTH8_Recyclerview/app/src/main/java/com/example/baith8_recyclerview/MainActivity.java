package com.example.baith8_recyclerview; import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
 import androidx.appcompat.app.AppCompatActivity; import androidx.recyclerview.widget.*; import java.util.*; public class MainActivity extends AppCompatActivity { protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_main);
        View root = findViewById(R.id.main);
        int padding = root.getPaddingTop();
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(padding + bars.left, padding + bars.top, padding + bars.right, padding + bars.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(root);
         RecyclerView r=findViewById(R.id.recyclerView);r.setLayoutManager(new LinearLayoutManager(this));ArrayList<MonAn>d=new ArrayList<>();d.add(new MonAn("Phở bò","Món ăn truyền thống Việt Nam",R.drawable.ic_food));d.add(new MonAn("Bún chả","Thịt nướng và bún tươi",R.drawable.ic_food));d.add(new MonAn("Bánh mì","Bánh mì kẹp thịt",R.drawable.ic_food));d.add(new MonAn("Cơm tấm","Cơm tấm sườn nướng",R.drawable.ic_food));d.add(new MonAn("Gỏi cuốn","Tôm, thịt và rau cuốn",R.drawable.ic_food));d.add(new MonAn("Chè đậu","Món tráng miệng ngọt",R.drawable.ic_food));r.setAdapter(new MonAnAdapter(d));}}