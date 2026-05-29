package com.example.ontap;

public class Country {
    private int Id;
    private String Name;
    private int Population;
    private int Flag;
    public Country(int id,String name, int population, int flag) {
        Id = id;
        Name = name;
        Population = population;
        Flag = flag;
    }
    public String getName() {
        return Name;
    }
    public int getPopulation() {
        return Population;
    }
    public int getFlag() {
        return Flag;
    }
    public void setName(String name){
        Name = name;
    }
    public void setPopulation(int population){
        Population = population;
    }
    public void setFlag(int flag){
        Flag = flag;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }
}
