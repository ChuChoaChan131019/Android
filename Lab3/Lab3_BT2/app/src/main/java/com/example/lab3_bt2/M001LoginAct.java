package com.example.lab3_bt2;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class M001LoginAct extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.m001_act_login);
        initViews();
    }
    private void initViews() {
        findViewById(R.id.tv_vi).setOnClickListener(v -> setLocale("vi"));
        findViewById(R.id.tv_en).setOnClickListener(v -> setLocale("en"));
        findViewById(R.id.tv_fr).setOnClickListener(v -> setLocale("fr"));
    }
    public void setLocale(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);

        Resources resources = getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);

        resources.updateConfiguration(config, resources.getDisplayMetrics());

        recreate();
    }
}