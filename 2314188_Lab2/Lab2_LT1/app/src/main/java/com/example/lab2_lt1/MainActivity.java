package com.example.lab2_lt1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab2_lt1.M000ActSplash;
import com.example.lab2_lt1.M001ActProfile;

public class MainActivity extends AppCompatActivity {

    Button btnAnimal ;
    Button btnProfile;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();
        initEvent();
    }
    private void initView()
    {
        btnAnimal = findViewById(R.id.btnAnimalSound);
        btnProfile = findViewById(R.id.btnProfile);
    }
    private void initEvent()
    {
        btnAnimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, M000ActSplash.class);
                startActivity(intent);
            }

        });
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, M001ActProfile.class);
                startActivity(intent);
            }
        });
    }
}