package com.example.foodidentrealtime.FoodClassification;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

// 确保 exportSchema 设置为 false
@Database(entities = {FoodRecord.class}, version = 1, exportSchema = false)
public abstract class FoodDatabase extends RoomDatabase {
    private static volatile FoodDatabase INSTANCE;

    public abstract FoodRecordDao foodRecordDao();

    public static FoodDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (FoodDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    FoodDatabase.class, "food_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
