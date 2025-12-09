package com.example.foodidentrealtime;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Handler;

import androidx.viewpager2.widget.ViewPager2;

import com.example.foodidentrealtime.MainHomeToolClass.AdviceActivity;
import com.example.foodidentrealtime.MainHomeToolClass.FoodAndRanking.FoodRankingActivity;
import com.example.foodidentrealtime.MainHomeToolClass.FoodClassification.FoodClassificationActivity;
import com.example.foodidentrealtime.MainHomeToolClass.MainGuessLike;
import com.example.foodidentrealtime.MainHomeToolClass.MedicatedFood;
import com.example.foodidentrealtime.MainHomeToolClass.MegimenAdvise;
import com.example.foodidentrealtime.MainHomeToolClass.RecommendAndFood.RecommendAndFood;
import com.example.foodidentrealtime.MainHomeToolClass.RecommendedFoodActivity;
import com.example.foodidentrealtime.MainHomeToolClass.SearchForDishes;
import com.example.foodidentrealtime.toolclass.AdPagerAdapter;

public class MainActivity extends AppCompatActivity {
    //底部导航栏所用变量
    private ImageView homepageview;
    private ImageView photographview;
    private ImageView recognizeview;
    private ImageView notepadview;
    private ImageView mineview;


   //广告轮播图所用的照片循环代码
    private ViewPager2 adViewPager;
    private int[] adImages = {
            R.drawable.food1, // 替换为你的广告图资源ID
            R.drawable.food2,
            R.drawable.food3,
            R.drawable.food4,
            R.drawable.food5,
            R.drawable.food6,
            R.drawable.food7
    };
    private Handler handler = new Handler();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        //推荐食品的按钮
        ImageView iv_recommendfood = findViewById(R.id.iv_recommendfood);
        iv_recommendfood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RecommendAndFood.class);
                startActivity(intent);
            }
        });



      //食品分类的按钮：
        ImageView iv_foodclassification = findViewById(R.id.iv_foodclassification);
        iv_foodclassification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FoodClassificationActivity.class);
                startActivity(intent);
            }
        });


        //食物排行点击按钮：
        // 食物排行按钮点击事件
        findViewById(R.id.iv_foodranking).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FoodRankingActivity.class);
                startActivity(intent);
            }
        });



//食品套餐跳转代码
        // 新增按钮点击事件

        ImageView iv_foodset = findViewById(R.id.iv_foodset);
        iv_foodset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RecommendedFoodActivity.class);
                startActivity(intent);
            }
        });






   //搜索栏跳转代码
        EditText edt_search = findViewById(R.id.edt_search);
        edt_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到减肥建议页面
                Intent intent = new Intent(MainActivity.this, SearchForDishes.class);
                startActivity(intent);
            }
        });





        //养生方法的代码


        ImageView   iv_regimen = findViewById(R.id.iv_regimen);
        iv_regimen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到减肥建议页面
                Intent intent = new Intent(MainActivity.this, MegimenAdvise.class);
                startActivity(intent);
            }
        });

        //药食同源的代码

        ImageView  iv_medicineandfood = findViewById(R.id. iv_medicineandfood);
        iv_medicineandfood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到减肥建议页面
                Intent intent = new Intent(MainActivity.this, MedicatedFood.class);
                startActivity(intent);
            }
        });

        //猜你喜欢的代码

        ImageView iv_ad_image2 = findViewById(R.id.iv_ad_image2);
        iv_ad_image2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到减肥建议页面
                Intent intent = new Intent(MainActivity.this, MainGuessLike.class);
                startActivity(intent);
            }
        });

        //减肥建议的代码
        ImageView btnGoToAdvice = findViewById(R.id.btnGoToAdvice);
        btnGoToAdvice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到减肥建议页面
                Intent intent = new Intent(MainActivity.this, AdviceActivity.class);
                startActivity(intent);
            }
        });


//广告的代码
        adViewPager = findViewById(R.id.ad_viewpager);

        // 设置适配器
        AdPagerAdapter adapter = new AdPagerAdapter(adImages);
        adViewPager.setAdapter(adapter);

        // 自动滚动广告
        final Runnable autoScroll = new Runnable() {
            @Override
            public void run() {
                int currentItem = adViewPager.getCurrentItem();
                int nextItem = currentItem + 1;
                if (nextItem >= adImages.length) {
                    nextItem = 0;
                }
                adViewPager.setCurrentItem(nextItem, true);
                handler.postDelayed(this, 3000); // 每3秒切换一次
            }
        };
        handler.postDelayed(autoScroll, 3000);














//1这是为底部导航栏设置的代码
       /* homepageview=findViewById(R.id.iv_homepage);
        homepageview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });*/
        //设置跳转页面，从首页往拍摄页面跳转---
        photographview=findViewById(R.id.iv_photograph);
        photographview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,PhotographActivity.class);
                startActivity(intent);
            }
        });
       //从首页跳转到识别页面
       recognizeview=findViewById(R.id.iv_recognize);
        recognizeview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, RecognizeActivity.class);
                startActivity(intent);
            }
        });
        //从首页跳转到记录页面
        notepadview=findViewById(R.id.iv_notepad);
        notepadview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, NotepadActivity.class);
                startActivity(intent);
            }
        });
        //从首页跳转到我的页面
        mineview=findViewById(R.id.iv_mine);
        mineview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, MineActivity.class);
                startActivity(intent);
            }
        });
//1---




    }
    //针对广告轮播图所设计
    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null); // 防止内存泄漏
    }

}