package com.example.vnedudluctk472314288;

public class Account {
    private int accid;
    private String accName;
    private double balance;
    public Account(){}
    public Account(int id, String accName, double balance) {
        this.accid = id;
        this.accName = accName;
        this.balance = balance;
    }
    public void setId(int id){
        this.accid = id;
    }
    public void setAccName(String accName){
        this.accName = accName;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public String getAccName(){
        return accName;
    }
    public double getBalance(){
        return balance;
    }
    public int getId(){
        return accid;
    }

    @Override
    public String toString() {
        return accName;
    }

}
