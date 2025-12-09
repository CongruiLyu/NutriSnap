package com.example.foodidentrealtime.MainHomeToolClass.RecommendAndFood;





public class FoodItem {
    private String name;
    private String calorie;
    private String protein;
    private String fat;
    private String carb;
    private String fiber;
    private String sugar;
    private String na;
    private String intro;
    private String photoName;
    private String category;

    public FoodItem(String name, String calorie, String protein, String fat, String carb,
                    String fiber, String sugar, String na, String intro, String photoName, String category) {
        this.name = name;
        this.calorie = calorie;
        this.protein = protein;
        this.fat = fat;
        this.carb = carb;
        this.fiber = fiber;
        this.sugar = sugar;
        this.na = na;
        this.intro = intro;
        this.photoName = photoName;
        this.category = category;
    }

    // Getter 方法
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

    public String getIntro() {
        return intro;
    }

    public String getPhotoName() {
        return photoName;
    }

    public String getCategory() {
        return category;
    }

    // 如果需要，您可以添加 Setter 方法
}

