package com.example.foodidentrealtime.FoodClassification;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "food_records")
public class FoodRecord {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String foodName;
    private float calorie; // 以千卡为单位
    private String date; // 格式：yyyy年MM月dd日

    // 构造函数
    public FoodRecord(String foodName, float calorie, String date) {
        this.foodName = foodName;
        this.calorie = calorie;
        this.date = date;
    }

    // Getter 和 Setter 方法
    public int getId() {
        return id;
    }

    public void setId(int id) { this.id = id; }

    public String getFoodName() {
        return foodName;
    }

    public float getCalorie() {
        return calorie;
    }

    public String getDate() {
        return date;
    }
}
