package com.example.foodidentrealtime.MainHomeToolClass.FoodAndRanking;



public class FoodItem {
    private String name;
    private String calorie;
    private String protein;
    private String fat;
    private String carb;
    private String fiber;
    private String sugar;
    private String na;
    private float value;  // 用于排序的营养成分值
    private String details;
    private String photoName;  // 新增：用于存储图片名称

    public FoodItem(String name, String calorie, String protein, String fat, String carb, String fiber, String sugar, String na, float value, String details, String photoName) {
        this.name = name;
        this.calorie = calorie;
        this.protein = protein;
        this.fat = fat;
        this.carb = carb;
        this.fiber = fiber;
        this.sugar = sugar;
        this.na = na;
        this.value = value;
        this.details = details;
        this.photoName = photoName;
    }

    public String getName() {
        return name;
    }

    public String getCalorie() {
        return calorie;
    }

    public String getProtein() {
        return protein;
    }

    public String getFat() {
        return fat;
    }

    public String getCarb() {
        return carb;
    }

    public String getFiber() {
        return fiber;
    }

    public String getSugar() {
        return sugar;
    }

    public String getNa() {
        return na;
    }

    public float getValue() {
        return value;
    }

    public String getDetails() {
        return details;
    }

    public String getPhotoName() {
        return photoName;
    }
}
