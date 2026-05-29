package com.example.lab2_lt1;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class M000ActSplash extends AppCompatActivity {
    private LinearLayout lnBgSplash;
    private ImageView ivIconAnimal;
    private View loadingView;
    private View btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.m001_act_splash);
        initViews();
        initEvent();
        startLoading();
        randomTheme();

    }


    private void initViews() {
        lnBgSplash = findViewById(R.id.ln_bg_splash);
        ivIconAnimal = findViewById(R.id.ic_animal);
        loadingView = findViewById(R.id.view_loading);
        btnBack = findViewById(R.id.btn_back);
    }
    private void initEvent() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                 finish();
            }
        });
    }
    private void randomTheme()
    {
        int[] listIc={
                R.drawable.ic_parrot,
                R.drawable.ic_dog,
                R.drawable.ic_penguin
        };
        int[] listBackground={
                R.color.purple_700,
                R.color.yellow,
                R.color.green
        };
        Random random=new Random();
        if (listIc.length > 0) {
            int randomIcon = random.nextInt(listIc.length);
            ivIconAnimal.setImageResource(listIc[randomIcon]);
        }
        if (listBackground.length > 0) {
            int randomBackground = random.nextInt(listBackground.length);
            lnBgSplash.setBackgroundColor(ContextCompat.getColor(this, listBackground[randomBackground]));
        }
    }
    private void startLoading() {
        if (loadingView != null) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    loadingView.setVisibility(View.GONE);
                }
            }, 2500);
        }
    }

}