package com.example.a2314288_lab8_bt2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ContributorsAdapter extends BaseAdapter {
    ArrayList<Contributors> list;
    public ContributorsAdapter(ArrayList<Contributors> list){
        this.list=list;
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
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = View.inflate(parent.getContext(), R.layout.item_contributors, null);
        Contributors movie = (Contributors)getItem(position);
        ImageView img = view.findViewById(R.id.imgContributors);
        img.setImageResource(movie.img);
        TextView txtName = view.findViewById(R.id.txtName);
        txtName.setText(movie.name);
        TextView txtview= view.findViewById(R.id.txtViews);
        txtview.setText(movie.views);
        return view;
    }
}
