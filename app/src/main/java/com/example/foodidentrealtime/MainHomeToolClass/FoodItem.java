package com.example.foodidentrealtime.MainHomeToolClass;






public class FoodItem {
    private int index;         // 在数组里的下标
    private String foodName;   // 食物名称
    private String calorie;    // 热量

    // 省略其他营养字段，这里只在搜索列表时先显示热量，如需更多可自行添加

    public int getIndex() {
        return index;
    }
    public void setIndex(int index) {
        this.index = index;
    }
    public String getFoodName() {
        return foodName;
    }
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }
    public String getCalorie() {
        return calorie;
    }
    public void setCalorie(String calorie) {
        this.calorie = calorie;
    }
}
