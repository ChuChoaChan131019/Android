package com.example.a2314288_sqlite_bt1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SQLiteHelper extends SQLiteOpenHelper {
    private static  String DB_NAME ="Employee";
    private static  int DB_VERSION =1;
    private SQLiteDatabase myDB;
    private Context context;

    public SQLiteHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context;
    }
    public void openDB() throws SQLException {
        if (myDB == null || !myDB.isOpen()) {
            myDB = getWritableDatabase();
        }
    }

    public void closeDB() {
        if (myDB != null && myDB.isOpen()) {
            myDB.close();
        }
        super.close();
    }
    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
    public void createTable() {
        String query = "create table if not exists Employee (id TEXT PRIMARY KEY, name TEXT, age INTEGER)";
        myDB.execSQL(query);
        if (getEmployeeCount() == 0) {
            insert(new Employee("NV-111", "Nguyễn Đại Nhân", 30));
            insert(new Employee("NV-112", "Trần Đại Nghĩa", 32));
            insert(new Employee("NV-113", "Hoàng Đại Lễ", 35));
            insert(new Employee("NV-114", "Phạm Đại Trí", 29));
            insert(new Employee("NV-115", "Trương Đại Tín", 33));
            insert(new Employee("NV-116", "Hồ Đại Đức", 28));
        }
    }
    public int getEmployeeCount() {
        String countQuery = "SELECT * FROM Employee";
        Cursor cursor = myDB.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();
        return count;
    }
    private void insert(Employee em) {
        ContentValues values = new ContentValues();
        values.put("id", em.getId());
        values.put("name", em.getName());
        values.put("age", em.getAge());
        myDB.insert("Employee", null, values);
    }
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        // Sử dụng myDB đã được mở từ hàm openDB()
        // Lưu ý: Cần đảm bảo openDB() đã được gọi trước khi dùng hàm này
        String query = "SELECT * FROM Employee";
        Cursor cursor = myDB.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                String id = cursor.getString(0);
                String name = cursor.getString(1);
                int age = cursor.getInt(2);
                list.add(new Employee(id, name, age));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // Xóa nhân viên
    public void deleteEmployee(String id) {
        // Sử dụng myDB
        myDB.delete("Employee", "id=?", new String[]{id});
    }
}
