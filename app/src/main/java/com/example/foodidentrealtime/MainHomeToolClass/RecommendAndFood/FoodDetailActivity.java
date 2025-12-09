package com.example.foodidentrealtime.MainHomeToolClass.RecommendAndFood;



import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.foodidentrealtime.R;


public class FoodDetailActivity extends AppCompatActivity {

    private ImageView foodImageView;
    private TextView foodNameTextView;
    private TextView foodCalorieTextView;
    private TextView foodProteinTextView;
    private TextView foodFatTextView;
    private TextView foodCarbTextView;
    private TextView foodFiberTextView;
    private TextView foodSugarTextView;
    private TextView foodNaTextView;
    private TextView foodIntroTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_detail4);

        // 初始化视图
        foodImageView = findViewById(R.id.foodImageView);
        foodNameTextView = findViewById(R.id.foodNameTextView);
        foodCalorieTextView = findViewById(R.id.foodCalorieTextView);
        foodProteinTextView = findViewById(R.id.foodProteinTextView);
        foodFatTextView = findViewById(R.id.foodFatTextView);
        foodCarbTextView = findViewById(R.id.foodCarbTextView);
        foodFiberTextView = findViewById(R.id.foodFiberTextView);
        foodSugarTextView = findViewById(R.id.foodSugarTextView);
        foodNaTextView = findViewById(R.id.foodNaTextView);
        foodIntroTextView = findViewById(R.id.foodIntroTextView);

        // 获取传递的数据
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

        // 设置数据到视图
        foodNameTextView.setText(foodName);
        foodCalorieTextView.setText("热量: " + foodCalorie);
        foodProteinTextView.setText("蛋白质: " + foodProtein);
        foodFatTextView.setText("脂肪: " + foodFat);
        foodCarbTextView.setText("碳水化合物: " + foodCarb);
        foodFiberTextView.setText("膳食纤维: " + foodFiber);
        foodSugarTextView.setText("糖: " + foodSugar);
        foodNaTextView.setText("钠: " + foodNa);
        foodIntroTextView.setText(foodIntro);

        // 设置食物图片
        int imageResId = getResources().getIdentifier(foodPhoto, "drawable", getPackageName());
        if (imageResId != 0) {
            foodImageView.setImageResource(imageResId);
        } else {
            foodImageView.setImageResource(R.drawable.sample0); // 默认图片
        }
    }
}
