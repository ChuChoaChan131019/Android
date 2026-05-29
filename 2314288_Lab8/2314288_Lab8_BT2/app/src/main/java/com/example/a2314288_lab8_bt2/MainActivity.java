package com.example.a2314288_lab8_bt2;

import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    String[] name = new String[]{"Maboo","Brandon","BBDS","placelight", "SameOldShawn","TheDarkKnight"};
    String[] views = new String[]{"283,297","100,466","81,762","75,497","252,433","69,138"};
    int[] img = new int[]{R.drawable.maboo,R.drawable.brandon,R.drawable.bbds,R.drawable.placelight,R.drawable.sameoldshawn,R.drawable.thedarkknight};

    GridView gvContributors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        intiView();

    }

    private void intiView(){
        gvContributors = findViewById(R.id.gvContributors);
        ArrayList<Contributors> list = new ArrayList<>(); // Dùng tạm class cũ hoặc đổi tên class cho chuẩn
        for (int i = 0; i < name.length; i++) {
            list.add(new Contributors(img[i], name[i], views[i]));
        }

        ContributorsAdapter adapter = new ContributorsAdapter(list);
        gvContributors.setAdapter(adapter);

    }
}