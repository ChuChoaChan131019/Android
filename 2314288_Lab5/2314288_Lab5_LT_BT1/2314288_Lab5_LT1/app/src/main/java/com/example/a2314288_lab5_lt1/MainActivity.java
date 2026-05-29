package com.example.a2314288_lab5_lt1;

import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private ImageView ivAnimal;
    private int[] animFiles = {R.anim.alpha, R.anim.rotate, R.anim.scale, R.anim.translate};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initViews();
    }
    private void initViews() {
        ivAnimal = findViewById(R.id.iv_animal);
        findViewById(R.id.bt_alpha).setOnClickListener(this);
        findViewById(R.id.bt_rotate).setOnClickListener(this);
        findViewById(R.id.bt_scale).setOnClickListener(this);
        findViewById(R.id.bt_trans).setOnClickListener(this);
        findViewById(R.id.bt_random).setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.bt_random) {
            Random rd = new Random();
            int randomIndex = rd.nextInt(animFiles.length);
            ivAnimal.startAnimation(AnimationUtils.loadAnimation(this, animFiles[randomIndex]));
        }
        else {
            int animRes = 0;
            if (v.getId() == R.id.bt_alpha) animRes = R.anim.alpha;
            else if (v.getId() == R.id.bt_rotate) animRes = R.anim.rotate;
            else if (v.getId() == R.id.bt_scale) animRes = R.anim.scale;
            else if (v.getId() == R.id.bt_trans) animRes = R.anim.translate;

            if (animRes != 0) {
                ivAnimal.startAnimation(AnimationUtils.loadAnimation(this, animRes));
            }
        }
    }
}