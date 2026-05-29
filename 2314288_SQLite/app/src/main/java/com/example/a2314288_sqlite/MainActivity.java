package com.example.a2314288_sqlite;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static final String SAVE_PREF = "save_pref";
    SQLiteHelper helper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        InitialDB();
        gotoLoginScreen();


    }
    private  void InitialDB(){
        helper = new SQLiteHelper(this);
        helper.openDB();
        helper.createTable();

    }
    private void gotoLoginScreen() {

        M000LoginFragment loginFragment = new M000LoginFragment(helper);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.ln_main, loginFragment)
                .commit();
    }
}