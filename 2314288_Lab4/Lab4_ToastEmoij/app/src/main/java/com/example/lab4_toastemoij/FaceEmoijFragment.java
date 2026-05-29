package com.example.lab4_toastemoij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class FaceEmoijFragment extends Fragment implements View.OnClickListener {
    private static final int[] ids = {R.id.iv_face1, R.id.iv_face2, R.id.iv_face3, R.id.iv_face4,
            R.id.iv_face5, R.id.iv_face6, R.id.iv_face7, R.id.iv_face8, R.id.iv_face9};
    private static final int[] iconDrawables = {
            R.drawable.ic_angry, R.drawable.ic_cry, R.drawable.ic_cute,
            R.drawable.ic_wow, R.drawable.ic_sick, R.drawable.ic_smile,
            R.drawable.ic_laugh, R.drawable.ic_sad, R.drawable.ic_sleep,
            R.drawable.ic_happybirthday // Icon thứ 10 cho đủ bộ
    };
    private Context mContext;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m001_frg_face_emoij, container, false);
        initViews(rootView);
        return rootView;
    }
    @Override
    public void onAttach(Context context) {
        mContext = context;
        super.onAttach(context);
    }
    private void initViews(View v) {
        for (int id : ids) {
            v.findViewById(id).setOnClickListener(this);
        }

        // Gán sự kiện cho nút Random
        v.findViewById(R.id.btn_random).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                randomizeIcons(v);
            }
        });
    }
    private void randomizeIcons(View rootView) {
        // 1. Tạo danh sách từ mảng iconDrawables
        List<Integer> listIcon = new ArrayList<>();
        for (int icon : iconDrawables) {
            listIcon.add(icon);
        }

        // 2. Xáo trộn danh sách icon
        Collections.shuffle(listIcon);

        // 3. Hiển thị ngẫu nhiên lên 9 ImageView
        for (int i = 0; i < ids.length; i++) {
            ImageView iv = rootView.findViewById(ids[i]);
            iv.setImageResource(listIcon.get(i));
        }
    }
    @Override
    public void onClick(View v) {
        ImageView ivFace = (ImageView) v;
        showToast(ivFace.getDrawable());
    }
    private void showToast(Drawable drawable) {
        Toast toast = new Toast(mContext);
        ImageView ivEmoij = new ImageView(mContext);
        ivEmoij.setImageDrawable(drawable);
        toast.setView(ivEmoij);
        toast.show();
    }
}