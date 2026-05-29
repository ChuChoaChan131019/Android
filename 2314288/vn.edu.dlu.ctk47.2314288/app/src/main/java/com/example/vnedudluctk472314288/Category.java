package com.example.vnedudluctk472314288;

public class Category {
    private int categoryId;
    private String categoryName;
    private int type;
    public Category(){}

    public Category(int categoryId, String categoryName, int type) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.type = type;
    }
    public void setId(int id){
        this.categoryId = id;
    }
    public void setName(String name){
        this.categoryName = name;
    }
    public void setType(int type){
        this.type = type;
    }
    public String getName(){
        return categoryName;
    }
    public int getId(){
        return categoryId;
    }
    @Override
    public String toString() {
        return categoryName;
    }

    public int getType() {
        return type;
    }
}
