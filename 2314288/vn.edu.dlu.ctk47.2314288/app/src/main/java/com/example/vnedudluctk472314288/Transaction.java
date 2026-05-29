package com.example.vnedudluctk472314288;

public class Transaction {
    private int id;
    private double amount;
    private String date;
    private int catId;
    private int accId;
    public Transaction(){}
    public Transaction(double amount, String date, int catId, int accId) {
        this.amount = amount;
        this.date = date;
        this.catId = catId;
        this.accId = accId;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int getCatId() { return catId; }
    public void setCatId(int catId) { this.catId = catId; }

    public int getAccId() { return accId; }
    public void setAccId(int accId) { this.accId = accId; }

}
