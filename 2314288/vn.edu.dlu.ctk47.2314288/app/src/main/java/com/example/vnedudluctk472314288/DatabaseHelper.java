package com.example.vnedudluctk472314288;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {
    Context context;
    private static final String DB_Name = "QuanLyThuChi.db";
    SQLiteDatabase myDB;
    public DatabaseHelper(@Nullable Context context) {
        super(context, DB_Name, null, 1);
    }
    public void openDB() throws SQLException{
        if(myDB == null)
            myDB = getWritableDatabase();
    }
    public void closeDB(){
        if(myDB != null)
            myDB.close();
        super.close();
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        createAccount(db);
        createCategory(db);
        createTransaction(db);
        seedInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public void createCategory(SQLiteDatabase myDB){
        String query ="create table if not exists Category (cat_id integer primary  key autoincrement," +
                "name text not null, type integer not null)";
        myDB.execSQL(query);
    }
    public void createAccount(SQLiteDatabase myDB){
        String query ="create table if not exists Account (acc_id integer primary  key autoincrement,acc_name text not null," +
                "balance real not null)";
        myDB.execSQL(query);
    }
    public void createTransaction(SQLiteDatabase myDB){
        String query ="create table if not exists [Transaction] (trans_id integer primary  key autoincrement,amount real not null," +
                "date text not null,cat_id integer not null,acc_id integer not null," +
                "foreign key (cat_id) references Category(cat_id)," +
                "foreign key (acc_id) references Account(acc_id))";
        myDB.execSQL(query);
    }
    private void seedInitialData(SQLiteDatabase db) {
        db.execSQL("insert into category (name, type) values ('Lương', 1)");
        db.execSQL("insert into category (name, type) values ('Thưởng', 1)");
        db.execSQL("insert into category (name, type) values ('Ăn uống', 0)");
        db.execSQL("insert into category (name, type) values ('Tiền nhà', 0)");
        db.execSQL("insert into category (name, type) values ('Di chuyển', 0)");

        db.execSQL("insert into account (acc_name, balance) values ('Tiền mặt', 5000000)");
        db.execSQL("insert into account (acc_name, balance) values ('Ngân hàng', 10000000)");
    }

}
