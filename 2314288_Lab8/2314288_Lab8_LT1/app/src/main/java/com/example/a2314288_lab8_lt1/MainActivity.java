package com.example.a2314288_lab8_lt1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    String[] title = new String[]{"Android", "iOS", "Window Phone"};
    String[] content = new String[]{"Đây là hệ điều hành Android", "Đây là hệ điều hành iOS", "Đây là hệ điều hành Window Phone"};
    int[] imgs = new int[]{R.drawable.android, R.drawable.ios, R.drawable.window};
    ListView lvMain;
    TextView txtDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.simple_list_item_1);
        initView();
        initEvent();

    }

    private void initView(){
        lvMain=findViewById(R.id.lvMain);
        txtDisplay=findViewById(R.id.txtDisplay);
        ArrayList<Product> list = new ArrayList<>();
        for(int i =0;i< title.length;i++){
            list.add(new Product(imgs[i],title[i],content[i]));
        }
        MyListViewAdapter adapter = new MyListViewAdapter(list);
        lvMain.setAdapter(adapter);
    }

    private void initEvent(){
        lvMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                txtDisplay.setText("Đang chọn "+title[position]);
            }
        });
    }

}