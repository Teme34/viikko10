package com.example.viikko10;

import java.util.ArrayList;

public class CarDataStorage {
    private static CarDataStorage storage;
    private String city;
    private int year;
    private ArrayList<CarData> carDataList;

    public CarDataStorage() {
        carDataList = new ArrayList<>();
    }

    public ArrayList<CarData> getCarDataList() {
        return carDataList;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void clearData() {
        carDataList.clear();
    }

    public String getCity() {
        return city;
    }

    public int getYear() {
        return year;
    }

    public void addCarData(CarData data) {
        carDataList.add(data);
    }

    public static CarDataStorage getInstance() {
        if (storage == null) {
            storage = new CarDataStorage();
        }
        return storage;
    }
}