package com.example.a2314288_lab8_bt1;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView lvMain;
    String[] name = new String[]{"Hamburger", "Bánh mì", "Bánh bao", "Bánh ú", "Bánh giò chay", "Bánh giò nhân thịt"};
    String[] desc = new String[]{"Bánh kẹp thịt trong",
            "Bánh mì kẹp thịt", "Bánh bao nhân thịt, trứng"
            , "Bánh ú dùng cho tết, lễ", "Bánh giò chay nếp tẻ",
            "Bánh giò nếp, tẻ nhân thịt"};
    String[] price = new String[]{"20.000đ", "15.000đ", "5.000đ", "10.000đ", "15.000đ", "20.000đ"};

    int[] image = new int[]{R.drawable.hamburger,
            R.drawable.banhmi, R.drawable.banhbao,
            R.drawable.banhu, R.drawable.banhgiochay,
            R.drawable.banhgio};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
        initEvent();

    }


    private void initView(){
        lvMain = findViewById(R.id.lvMain);
        ArrayList<Food> list = new ArrayList<>();
        for (int i = 0; i < name.length; i++) {
            list.add(new Food(image[i], name[i], desc[i], price[i]));
        }
        FoodAdapter adapter = new FoodAdapter(list);
        lvMain.setAdapter(adapter);
    }
    private void initEvent(){
        lvMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedFood = name[position];

                 Toast.makeText(MainActivity.this, "Bạn chọn: " + selectedFood, Toast.LENGTH_SHORT).show();
            }
        });
    }
}