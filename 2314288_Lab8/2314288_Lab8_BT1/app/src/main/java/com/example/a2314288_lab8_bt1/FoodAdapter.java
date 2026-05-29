package com.example.a2314288_lab8_bt1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class FoodAdapter extends BaseAdapter {
    ArrayList<Food> list;
    public FoodAdapter(ArrayList<Food> list){
        this.list = list;
    }
    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        if (view == null) {
            view = View.inflate(parent.getContext(), R.layout.row, null);
        }
        Food food = (Food) getItem(position);

        ImageView img = view.findViewById(R.id.imgFood);
        TextView name = view.findViewById(R.id.txtFoodName);
        TextView desc = view.findViewById(R.id.txtFoodDesc);
        TextView price = view.findViewById(R.id.txtFoodPrice);

        img.setImageResource(food.image);
        name.setText(food.name);
        desc.setText(food.desc);
        price.setText("Giá: " + food.price);

        return view;
    }
}
