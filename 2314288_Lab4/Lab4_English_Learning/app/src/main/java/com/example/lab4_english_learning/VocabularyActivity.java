package com.example.lab4_english_learning;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class VocabularyActivity extends AppCompatActivity {
    private TextView tvTitle;
    private ListView lvVocab;
    private ImageView ivBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.m001_act_vocabulary);
        initViews();
        initData(); // Hàm này để xử lý nhận và hiển thị dữ liệu
        initEvents();
    }

    private void initViews() {
        tvTitle = findViewById(R.id.tv_title);
        lvVocab = findViewById(R.id.lv_vocab);
        ivBack = findViewById(R.id.iv_back);
    }

    private void initData() {
        // Nhận dữ liệu từ Intent
        String title = getIntent().getStringExtra("TOPIC_NAME");
        String[] data = getIntent().getStringArrayExtra("LIST_DATA");

        if (title != null) {
            tvTitle.setText(title);
        }

        if (data != null) {
            // Sử dụng ArrayAdapter để hiển thị lên ListView
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    data
            );
            lvVocab.setAdapter(adapter);
        }
    }

    private void initEvents() {
        // Xử lý sự kiện nút quay lại
        ivBack.setOnClickListener(v -> finish());

        // Bạn có thể thêm sự kiện click vào từng từ vựng trong ListView ở đây nếu muốn
        lvVocab.setOnItemClickListener((parent, view, position, id) -> {
            String selectedWord = (String) parent.getItemAtPosition(position);
            Toast.makeText(this, "Bạn vừa chọn từ: " + selectedWord, Toast.LENGTH_SHORT).show();
        });
    }
}