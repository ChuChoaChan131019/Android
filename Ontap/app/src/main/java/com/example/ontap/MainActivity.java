package com.example.ontap;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private GridView gvCountry;
    private ArrayList<Country> countryList;
    private CountryAdapter adapter;
    private SQLiteHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        gvCountry = findViewById(R.id.grid_view);

        countryList = new ArrayList<>();

        db = new SQLiteHelper(this);
        db.openDB();
        db.createTable();
        Cursor cursor = db.getAll();
        if(cursor.getCount() == 0){

            db.insert(new Country(1,"Vietnam",100000000,R.drawable.vn));
            db.insert(new Country(2,"Japan",125000000,R.drawable.jp));
            db.insert(new Country(3,"Korea",52000000,R.drawable.kr));

        }
        while(cursor.moveToNext()){

            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            int population = cursor.getInt(2);
            int flag = cursor.getInt(3);

            countryList.add(new Country(id,name,population,flag));
        }
        adapter = new CountryAdapter(this, R.layout.detail_country, countryList);
        gvCountry.setAdapter(adapter);
    }
}