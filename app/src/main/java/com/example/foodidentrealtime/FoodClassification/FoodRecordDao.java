package com.example.foodidentrealtime.FoodClassification;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FoodRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FoodRecord record);

    @Query("SELECT * FROM food_records ORDER BY date DESC, id DESC")
    List<FoodRecord> getAllRecords();

    @Query("SELECT * FROM food_records WHERE date = :date ORDER BY id DESC")
    List<FoodRecord> getRecordsByDate(String date);
}
