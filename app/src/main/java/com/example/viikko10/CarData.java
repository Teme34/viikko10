package com.example.viikko10;

public class CarData {
    private String type;
    private int amount;

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public CarData(Integer type, int amount) {
        this.type = String.valueOf(type);
        this.amount = amount;
    }

}
