package com.example.foodidentrealtime.MainHomeToolClass.FoodAndRanking;


import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

;import com.example.foodidentrealtime.R;

public class FoodDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_detail2);

        // 获取从FoodRankingActivity传递过来的数据
        String foodName = getIntent().getStringExtra("foodName");
        String foodCalorie = getIntent().getStringExtra("foodCalorie");
        String foodProtein = getIntent().getStringExtra("foodProtein");
        String foodFat = getIntent().getStringExtra("foodFat");
        String foodCarb = getIntent().getStringExtra("foodCarb");
        String foodFiber = getIntent().getStringExtra("foodFiber");
        String foodSugar = getIntent().getStringExtra("foodSugar");
        String foodNa = getIntent().getStringExtra("foodNa");
        String foodDetails = getIntent().getStringExtra("foodDetails");
        String foodPhotoName = getIntent().getStringExtra("foodPhoto");

        // 获取ImageView和TextView
        ImageView foodImageView = findViewById(R.id.food_image);
        TextView foodNameTextView = findViewById(R.id.food_name);
        TextView foodCalorieTextView = findViewById(R.id.food_calorie);
        TextView foodProteinTextView = findViewById(R.id.food_protein);
        TextView foodFatTextView = findViewById(R.id.food_fat);
        TextView foodCarbTextView = findViewById(R.id.food_carb);
        TextView foodFiberTextView = findViewById(R.id.food_fiber);
        TextView foodSugarTextView = findViewById(R.id.food_sugar);
        TextView foodNaTextView = findViewById(R.id.food_na);
        TextView foodDetailsTextView = findViewById(R.id.food_details);

        // 根据图片名称加载图片
        int imageResId = getResources().getIdentifier(foodPhotoName, "drawable", getPackageName());
        foodImageView.setImageResource(imageResId);

        // 设置TextView来展示详细信息
        foodNameTextView.setText(foodName);
        foodCalorieTextView.setText(foodCalorie);
        foodProteinTextView.setText(foodProtein);
        foodFatTextView.setText(foodFat);
        foodCarbTextView.setText(foodCarb);
        foodFiberTextView.setText(foodFiber);
        foodSugarTextView.setText(foodSugar);
        foodNaTextView.setText(foodNa);
        foodDetailsTextView.setText(foodDetails);
    }
}


