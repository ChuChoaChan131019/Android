package com.example.a2314288_lab3;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;


public class M000SplashFrg extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 1. Inflate layout và lưu vào biến view
        View view = inflater.inflate(R.layout.m000_frg_splash, container, false);

        // 2. Gọi hàm khởi tạo
        initViews(view);

        return view;
    }

    private void initViews(View view) {
        // --- XỬ LÝ SWITCH ---
        Switch swRotate = view.findViewById(R.id.sw_rotate);

        swRotate.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // Kiểm tra getActivity() khác null để tránh lỗi crash
                if (getActivity() != null) {
                    if (isChecked) {
                        // Cho phép xoay tự do
                        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR);
                    } else {
                        // Khóa chiều dọc
                        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                    }
                }
            }
        });

        // new Handler().postDelayed(this::gotoM001Screen, 2000);
    }

    private void gotoM001Screen() {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).gotoM001Screen(); // Đảm bảo MainActivity có hàm này
        }
    }


}