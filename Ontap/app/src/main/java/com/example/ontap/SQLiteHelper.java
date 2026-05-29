package com.example.ontap;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class SQLiteHelper extends SQLiteOpenHelper {
    Context context;
    private static String DB_Name ="country.db";
    SQLiteDatabase  myDB;

    public SQLiteHelper(@Nullable Context context) {
        super(context, DB_Name, null, 1);
        this.context = context;
    }
    public void openDB() throws SQLiteException {
        if(myDB == null){
            myDB = this.getWritableDatabase();
        }
    }
    public void closeDB() {
        if (myDB != null) {
            myDB.close();
        }
        super.close();
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String query ="create table if not exists country" +
                "(id integer primary key autoincrement, " +
                "name text, population integer, " +
                "flag integer)";
        myDB.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS country");
        onCreate(db);
    }
    public void createTable(){
        String query ="create table if not exists country" +
                "(id integer primary key autoincrement, " +
                "name text, population integer, " +
                "flag integer)";
        myDB.execSQL(query);
    }
    public void insert(Country country){
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", country.getName());
        contentValues.put("population", country.getPopulation());
        contentValues.put("flag", country.getFlag());
        myDB.insert("country", null, contentValues);
    }
    public void update(Country country){
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", country.getName());
        contentValues.put("population", country.getPopulation());
        contentValues.put("flag", country.getFlag());
        myDB.update("country", contentValues, "id = ?", new String[]{String.valueOf(country.getId())});

    }
    public void delete(int id){
        myDB.delete("country", "id = ?", new String[]{String.valueOf(id)});
    }
    public Cursor getAll(){
        return myDB.rawQuery("SELECT * FROM country", null);
    }
}
