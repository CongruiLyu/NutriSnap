package com.example.foodidentrealtime.MainHomeToolClass.FoodClassification;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.foodidentrealtime.R;



import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;



public class FoodDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_detail3);


        // 获取传递过来的数据
        String foodName = getIntent().getStringExtra("foodName");
        String foodCalorie = getIntent().getStringExtra("foodCalorie");
        String foodProtein = getIntent().getStringExtra("foodProtein");
        String foodFat = getIntent().getStringExtra("foodFat");
        String foodCarb = getIntent().getStringExtra("foodCarb");
        String foodFiber = getIntent().getStringExtra("foodFiber");
        String foodSugar = getIntent().getStringExtra("foodSugar");
        String foodNa = getIntent().getStringExtra("foodNa");
        String foodIntro = getIntent().getStringExtra("foodIntro");
        String foodPhoto = getIntent().getStringExtra("foodPhoto");

        // 初始化视图
        ImageView foodImageView = findViewById(R.id.food_image);
        TextView foodNameTextView = findViewById(R.id.food_name);
        TextView foodCalorieTextView = findViewById(R.id.food_calorie);
        TextView foodProteinTextView = findViewById(R.id.food_protein);
        TextView foodFatTextView = findViewById(R.id.food_fat);
        TextView foodCarbTextView = findViewById(R.id.food_carb);
        TextView foodFiberTextView = findViewById(R.id.food_fiber);
        TextView foodSugarTextView = findViewById(R.id.food_sugar);
        TextView foodNaTextView = findViewById(R.id.food_na);
        TextView foodIntroTextView = findViewById(R.id.food_intro);

        // 设置图片
        int imageResId = getResources().getIdentifier(foodPhoto, "drawable", getPackageName());
        if (imageResId != 0) {
            foodImageView.setImageResource(imageResId);
        } else {
            // 设置默认图片或处理未找到图片的情况
            foodImageView.setImageResource(R.drawable.sample0); // 确保有一个默认图片
        }

        // 设置文本信息
        foodNameTextView.setText(foodName);
        foodCalorieTextView.setText("热量: " + foodCalorie);
        foodProteinTextView.setText("蛋白质: " + foodProtein);
        foodFatTextView.setText("脂肪: " + foodFat);
        foodCarbTextView.setText("碳水化合物: " + foodCarb);
        foodFiberTextView.setText("膳食纤维: " + foodFiber);
        foodSugarTextView.setText("糖: " + foodSugar);
        foodNaTextView.setText("钠: " + foodNa);
        foodIntroTextView.setText("介绍: " + foodIntro);
    }
}
