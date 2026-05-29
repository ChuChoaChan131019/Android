package com.example.a2314288_lab7_bt3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView tvR, tvG, tvB;
    private SeekBar sbR, sbG, sbB;
    private View viewRGB, viewCMY;
    private int r=0, g=0, b=0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
        initEvent();
    }
    private void initView(){
        tvR = findViewById(R.id.tv_R);
        tvG = findViewById(R.id.tv_G);
        tvB = findViewById(R.id.tv_B);
        sbR = findViewById(R.id.sb_R);
        sbG = findViewById(R.id.sb_G);
        sbB = findViewById(R.id.sb_B);
        viewRGB = findViewById(R.id.viewRGB);
        viewCMY = findViewById(R.id.viewCMY);
    }
    private void initEvent() {
        SeekBar.OnSeekBarChangeListener colorChangeListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int id = seekBar.getId();
                if (id == R.id.sb_R) {
                    r = progress;
                } else if (id == R.id.sb_G) {
                    g = progress;
                } else if (id == R.id.sb_B) {
                    b = progress;
                }

                updateUI();
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        };
        sbR.setOnSeekBarChangeListener(colorChangeListener);
        sbG.setOnSeekBarChangeListener(colorChangeListener);
        sbB.setOnSeekBarChangeListener(colorChangeListener);
    }
    private void updateUI() {
        tvR.setText("R = " + r);
        tvG.setText("G = " + g);
        tvB.setText("B = " + b);
        viewRGB.setBackgroundColor(Color.rgb(r, g, b));
        int c = 255 - r;
        int m = 255 - g;
        int y = 255 - b;
        viewCMY.setBackgroundColor(Color.rgb(c, m, y));
    }

}