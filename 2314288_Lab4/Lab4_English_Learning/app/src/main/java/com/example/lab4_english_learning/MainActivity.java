package com.example.lab4_english_learning;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView ivback;
    private static final int[] ID_DRAWABLES = {R.drawable.ic_mess, R.drawable.ic_traveling,
            R.drawable.ic_medical,
            R.drawable.ic_hotel, R.drawable.ic_restaurant, R.drawable.ic_bar,
            R.drawable.ic_store, R.drawable.ic_work, R.drawable.ic_time, R.drawable.ic_education,
            R.drawable.ic_entertainment};
    private static final int[] ID_TEXTS = {R.string.txt_mess, R.string.txt_flight, R.string.txt_hospital,
            R.string.txt_hotel, R.string.txt_restaurant, R.string.txt_coctail,
            R.string.txt_store, R.string.txt_work, R.string.txt_time, R.string.txt_education, R.string.txt_movie};
    private static final String[][] VOCABULARIES = {
            {"Hello - Xin chào", "Hi - Chào", "Greeting - Lời chào"},
            {"Plane - Máy bay", "Ticket - Vé", "Airport - Sân bay"},
            {"Doctor - Bác sĩ", "Hospital - Bệnh viện", "Medicine - Thuốc"},
            {"Room - Phòng", "Reception - Lễ tân", "Check-in - Nhận phòng"},
            {"Menu - Thực đơn", "Chef - Đầu bếp", "Table - Bàn"},
            {"Beer - Bia", "Wine - Rượu", "Music - Âm nhạc"},
            {"Price - Giá", "Buy - Mua", "Cart - Giỏ hàng"},
            {"Office - Văn phòng", "Boss - Sếp", "Meeting - Cuộc họp"},
            {"Watch - Đồng hồ", "Clock - Đồng hồ treo", "Hour - Giờ"},
            {"Book - Sách", "Teacher - Giáo viên", "School - Trường"},
            {"Movie - Phim", "Popcorn - Bắp rang", "Actor - Diễn viên"}
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
    }
    private void initView(){
        ivback = findViewById(R.id.iv_back);
        LinearLayout lnMain = findViewById(R.id.ln_main);
        lnMain.removeAllViews();
        for (int i = 0; i < ID_DRAWABLES.length; i++) {
            View v = LayoutInflater.from(this).inflate(R.layout.item_topic, null);
            ImageView ivTopic = v.findViewById(R.id.iv_topic);
            TextView tvTopic = v.findViewById(R.id.tv_topic);
            ivTopic.setImageResource(ID_DRAWABLES[i]);
            tvTopic.setText(ID_TEXTS[i]);
            LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    1.0f
            );
            initEvent(v,i);
            v.setLayoutParams(param);
            lnMain.addView(v);
        }

    }
    private void initEvent(View v, int i){
        v.setOnClickListener(view->finish());
        v.setOnClickListener(view -> {
            // 1. Hiển thị Toast (Yêu cầu cơ bản)
            String topicName = getString(ID_TEXTS[i]);
            Toast.makeText(this, "Topic: " + topicName, Toast.LENGTH_SHORT).show();

            // 2. Chuyển Activity (Yêu cầu cải tiến)
            Intent intent = new Intent(MainActivity.this, VocabularyActivity.class);
            intent.putExtra("TOPIC_NAME", topicName);
            intent.putExtra("LIST_DATA", VOCABULARIES[i]);
            startActivity(intent);
        });
    }


}