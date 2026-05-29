package com.example.ontap;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class CountryAdapter extends BaseAdapter {
    private Context context;
    private int layout;
    private ArrayList<Country> countries;
    public CountryAdapter(Context context, int layout, ArrayList<Country> countries) {
        this.context = context;
        this.layout = layout;
        this.countries = countries;
    }

    @Override
    public int getCount() {
        return countries.size();
    }

    @Override
    public Object getItem(int position) {
        return countries.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup viewGroup) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = inflater.inflate(layout, null);

        ImageView imgFlag = view.findViewById(R.id.img_flag);
        TextView tvName = view.findViewById(R.id.tv_name);
        TextView tvPopulation = view.findViewById(R.id.tv_population);
        Country c = countries.get(position);
        tvName.setText(c.getName());
        tvPopulation.setText(String.valueOf(c.getPopulation()));
        imgFlag.setImageResource(c.getFlag());
        return view;

    }
}
