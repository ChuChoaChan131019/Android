package com.example.a2314288_sqlite;

public class Account {
    String email;
    String pass;
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setPass(String pass){
        this.pass = pass;
    }
    public String getPass(){
        return pass;
    }
    public Account(String email, String pass){
        this.email = email;
        this.pass = pass;
    }
}
