package com.example.lab2_lt1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class M001ActProfile extends AppCompatActivity {

    private ImageView imgPhone;
    private TextView tvPhoneNumber;
    private View btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.m001_act_profile);
        initView();
        initEvent();

    }
    private void initView()
    {
        imgPhone= findViewById(R.id.ic_phone);
        tvPhoneNumber= findViewById(R.id.phoneNumber);
        btnBack= findViewById(R.id.btn_back);

    }
    private void initEvent()
    {
        imgPhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialPhoneNumber();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    private void dialPhoneNumber() {
        String phoneNumber = tvPhoneNumber.getText().toString();

        if (!phoneNumber.isEmpty()) {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phoneNumber));
            startActivity(intent);
        }
    }
}