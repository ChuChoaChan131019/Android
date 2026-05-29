package com.example.vnedudluctk472314288;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    private SQLiteDatabase db;
    private DatabaseHelper dbHelper;

    public TransactionDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }
    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from account", null);
        while (cursor.moveToNext())
        {
            Account acc = new Account();
            acc.setId(cursor.getInt(0));
            acc.setAccName(cursor.getString(1));
            acc.setBalance(cursor.getDouble(2));
            list.add(acc);
        }
        cursor.close();
        return list;
    }
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from category", null);
        while (cursor.moveToNext()) {
            Category cat = new Category();
            cat.setId(cursor.getInt(0));
            cat.setName(cursor.getString(1));
            cat.setType(cursor.getInt(2));

            list.add(cat);
        }
        cursor.close();
        return list;
    }
    public Cursor getAllTransactions() {
        db = dbHelper.getReadableDatabase();
        String sql = "select t.trans_id, t.amount, t.date, c.name as cat_name, a.acc_name, c.type " +
                "from [Transaction] t " +
                "join Category c on t.cat_id = c.cat_id " +
                "join Account a on t.acc_id = a.acc_id " +
                "order by t.trans_id desc";
        return db.rawQuery(sql, null);
    }
    public boolean addTransaction(Transaction trans, int type) {
        db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", trans.getAmount());
        values.put("date", trans.getDate());
        values.put("cat_id", trans.getCatId());
        values.put("acc_id", trans.getAccId());

        long result = db.insert("[Transaction]", null, values);

        if (result != -1) {
            updateAccountBalance(trans.getAccId(), trans.getAmount(), type);
            return true;
        }
        return false;
    }
    private void updateAccountBalance(int accId, double amount, int type) {
        db = dbHelper.getWritableDatabase();
        if (type == 1) {
            db.execSQL("update Account set balance = balance + ? where acc_id = ?", new Object[]{amount, accId});
        } else {
            db.execSQL("update Account set balance = balance - ? where acc_id = ?", new Object[]{amount, accId});
        }
    }
    public boolean deleteTransaction(int transId) {
        db = dbHelper.getWritableDatabase();
        int rows = db.delete("[Transaction]", "trans_id = ?", new String[]{String.valueOf(transId)});
        return rows > 0;
    }
    public boolean updateTransaction(Transaction trans) {
        db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", trans.getAmount());
        values.put("date", trans.getDate());
        values.put("cat_id", trans.getCatId());
        values.put("acc_id", trans.getAccId());

        int rows = db.update("[Transaction]", values, "trans_id = ?", new String[]{String.valueOf(trans.getId())});
        return rows > 0;
    }
}
