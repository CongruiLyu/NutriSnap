package com.example.foodidentrealtime.MainHomeToolClass;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.foodidentrealtime.R;
public class RecommendedFoodActivity extends AppCompatActivity implements RecommendedFoodAdapter.OnItemClickListener {

    private RecyclerView rvRecommendedFood;
    private RecommendedFoodAdapter adapter;
    private List<FoodItem> recommendedFoodList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recommended_food);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initView();
        initData();
        initAdapter();
    }

    private void initView() {
        rvRecommendedFood = findViewById(R.id.rv_recommended_food);
        rvRecommendedFood.setLayoutManager(new LinearLayoutManager(this));
    }

    private void initData() {
        recommendedFoodList = new ArrayList<>();
        // 为了访问 MainActivity 那些静态数组，这里演示直接写同样的数据
        // 实际可做成一个 DataProvider 或单例来管理所有食物数据，统一访问
        String[] dishNames = {
                "酸菜","炒饭","蛋花汤","糖醋里脊","早餐卷","粥","西葫芦大豆汤","青椒鸡丁","馄饨","炒肉芹菜","南瓜泥","腌菜/泡菜","白菜豆腐","蛋饺","玉米炒虾","酸菜","炒火腿","青椒炒牛肉","烤鸭","红烧带鱼","肉丸","红烧鸡腿","脆皮鳕鱼棒","肉酱意大利面","熏鱼","腌鱿鱼","青椒猪肉","烤鸭","炒豆腐","炒土豆丝","腌萝卜","火腿披萨","紫甘蓝","粥","麻辣豆腐","红烧秋葵蘑菇","红糖馒头","豆沙包","新鲜水果沙拉","炒扁豆","红糖蛋糕","青椒炒猪肉片","芹菜炒黄豆芽","蘑菇披萨","豆腐","炒猪肝","炒茄子","炒肉生菜","醋粉丝","青椒炖豆腐","牛排","炒金针菇花菜","牛排","包菜粉丝","猪肉包","白菜粉丝","烤鸭肉","蛋饼","海带蛋汤","椒盐鸡","炸鸡翅","糖醋鸡胸","洋葱炒蛋","酸辣土豆丝","干锅土豆片","烤肉蘑菇","土豆","蛋汤","炒时令蔬菜","梅花花生","面条","炒蘑菇片","风干牛肉","蒸包子","宫保鸡丁","海带汤","海鲜面","鸡蛋","皮蛋豆腐","葱花包子","煮花菜","大肉丸","蟹黄","蛋糕","炒花菜","奶油夹心蒸包","豆芽","家常炒豆腐","炒虾仁","菌菇炒肉","麻辣鸡块","红烧土豆","土豆香肠","炒豆","炒糯米团","小米粥","炒绿豆炒蘑菇","蔬菜包","煎饺","腌鸡爪","香肠","腌菜烤肉","炒鸡肉青豆","炒豆芽","芹菜豆腐","白菜","糖拌番茄","冰茶","猪排","烤鸡","炒面","腌绿豆","台湾米卷","红烧金针菇","花生","炒酱菜炒黄豆","炸薯条","菲力牛排","花菜","米酒汤","蒸白蟹","香蕉牛奶蛋糕","西红柿炒蛋","菠萝披萨","蒜泥肉丝","米饭","腌牛肉","炸鲤鱼","水果披萨","炸比目鱼","番茄汤","蒸蛋","黑米粥","香辣鸭","混合绿豆芽","月饼","洋葱圈","日式豆腐","炒西葫芦","烤牛肉洋葱","香蕉","绿叶蔬菜蘑菇","蒸全麦","花生奶","玉米","炸虾","煮鸡蛋","海带沙拉","烤鸡翅","沙拉","炸蘑菇","炸土豆片","香肠","油条（半份）","海鲜饭","鸡丝汤","凉拌粉丝","红烧茄子","红烧排骨","鸡块","牛肉干饭","炖面条","烤猪肋排","番茄","蒸鸡辣酱","奥尔良鸡翅","蒜蓉面包","特别鸡块","蒸黄花鱼","经典披萨","啤酒鸭","莲藕片","土豆牛肉","腌黄瓜","洋葱烤里脊","鸡肉酱面","炸土豆","甜薯乐乐","烤虾","炸鸡排","菲力意面","炸花菜胡萝卜","西葫芦","玉米包子","奶奶的腌芥菜","至尊披萨","椰子奶昔","凉拌黄瓜","酸菜炒鱿鱼","炒苦瓜","炸鸡翅根","凉拌豆类","鸭腿","糖醋排骨","重庆风味红烧血肠","凉拌豆腐","南瓜粥","蒸猪肉饺子","豆浆","熟虾","红烧猪肉","炸秋葵","蘑菇沙拉","炒四季豆","千层豆腐","葱油面","包菜米线","酸菜辣椒炖鱼","蒸蛋肉末","炒酸菜","麸皮","自制腐竹","苹果","红枣南瓜","蛋挞","炒生菜","糖醋鸡块","炒蛋豆类","爆米花鸡","煮卷心菜","炸鸡胗"

        };
        String[] dishCalories = {
                "20 千卡/100g",
                "151 千卡/100g",
                "30 千卡/100g",
                "209 千卡/100g",
                "200 千卡/100g",
                "46 千卡/100g",
                "50 千卡/100g",
                "120 千卡/100g",
                "120 千卡/100g",
                "100 千卡/100g",
                "40 千卡/100g",
                "20 千卡/100g",
                "50 千卡/100g",
                "200 千卡/100g",
                "150 千卡/100g",
                "250 千卡/100g",
                "150 千卡/100g",
                "240 千卡/100g",
                "180 千卡/100g",
                "250 千卡/100g",
                "200 千卡/100g",
                "220 千卡/100g",
                "150 千卡/100g",
                "200 千卡/100g",
                "80 千卡/100g",
                "150 千卡/100g",
                "100 千卡/100g",
                "120 千卡/100g",
                "20 千卡/100g",
                "250 千卡/100g",
                "25 千卡/100g",
                "150 千卡/100g",
                "100 千卡/100g",
                "230 千卡/100g",
                "250 千卡/100g",
                "50 千卡/100g",
                "80 千卡/100g",
                "350 千卡/100g",
                "150 千卡/100g",
                "70 千卡/100g",
                "220 千卡/100g",
                "81 千卡/100g",
                "180 千卡/100g",
                "120 千卡/100g",
                "100 千卡/100g",
                "100 千卡/100g",
                "100 千卡/100g",
                "250 千卡/100g",
                "80 千卡/100g",
                "90 千卡/100g",
                "250 千卡/100g",
                "70 千卡/100g",
                "240 千卡/100g",
                "200 千卡/100g",
                "30 千卡/100g",
                "250 千卡/100g",
                "290 千卡/100g",
                "180 千卡/100g",
                "150 千卡/100g",
                "120 千卡/100g",
                "150 千卡/100g",
                "200 千卡/100g",
                "76 千卡/100g",
                "30 千卡/100g",
                "50 千卡/100g",
                "570 千卡/100g",
                "138 千卡/100g",
                "80 千卡/100g",
                "250 千卡/100g",
                "250 千卡/100g",
                "143 千卡/100g",
                "100 千卡/100g",
                "250 千卡/100g",
                "30 千卡/100g",
                "250 千卡/100g",
                "350 千卡/100g",
                "80 千卡/100g",
                "300 千卡/100g",
                "25 千卡/100g",
                "100 千卡/100g",
                "120 千卡/100g",
                "150 千卡/100g",
                "250 千卡/100g",
                "150 千卡/100g",
                "200 千卡/100g",
                "200 千卡/100g",
                "46 千卡/100g",
                "100 千卡/100g",
                "200 千卡/100g",
                "220 千卡/100g",
                "150 千卡/100g",
                "250 千卡/100g",
                "80 千卡/100g",
                "15 千卡/100g",
                "50 千卡/100g",
                "30 千卡/100g",
                "250 千卡/100g",
                "200 千卡/100g",
                "200 千卡/100g",
                "80 千卡/100g",
                "80 千卡/100g",
                "100 千卡/100g",
                "290 千卡/100g",
                "250 千卡/100g",
                "30 千卡/100g",
                "50 千卡/100g",
                "90 千卡/100g",
                "300 千卡/100g",
                "84 千卡/100g",
                "220 千卡/100g",
                "150 千卡/100g",
                "116 千卡/100g",
                "250 千卡/100g",
                "200 千卡/100g",
                "220 千卡/100g",
                "200 千卡/100g",
                "30 千卡/100g",
                "61 千卡/100g",
                "50 千卡/100g",
                "250 千卡/100g",
                "80 千卡/100g",
                "400 千卡/100g",
                "150 千卡/100g",
                "81 千卡/100g",
                "80 千卡/100g",
                "200 千卡/100g",
                "91 千卡/100g",
                "50 千卡/100g",
                "200 千卡/100g",
                "150 千卡/100g",
                "106 千卡/100g",
                "200 千卡/100g",
                "143 千卡/100g",
                "30 千卡/100g",
                "250 千卡/100g",
                "50 千卡/100g",
                "150 千卡/100g",
                "150 千卡/100g",
                "220 千卡/100g",
                "150 千卡/100g",
                "100 千卡/100g",
                "120 千卡/100g",
                "200 千卡/100g",
                "116 千卡/100g",
                "150 千卡/100g",
                "250 千卡/100g",
                "200 千卡/100g",
                "150 千卡/100g",
                "210 千卡/100g",
                "50 千卡/100g",
                "150 千卡/100g",
                "312 千卡/100g",
                "300 千卡/100g",
                "220 千卡/100g",
                "150 千卡/100g",
                "30 千卡/100g",
                "100 千卡/100g",
                "120 千卡/100g",
                "200 千卡/100g",
                "250 千卡/100g",
                "200 千卡/100g",
                "150 千卡/100g",
                "250 千卡/100g",
                "18 千卡/100g",
                "150 千卡/100g",
                "220 千卡/100g",
                "350 千卡/100g",
                "250 千卡/100g",
                "120 千卡/100g",
                "250 千卡/100g",
                "220 千卡/100g",
                "70 千卡/100g",
                "150 千卡/100g",
                "20 千卡/100g",
                "180 千卡/100g",
                "200 千卡/100g",
                "312 千卡/100g",
                "120 千卡/100g",
                "120 千卡/100g",
                "300 千卡/100g",
                "200 千卡/100g",
                "150 千卡/100g",
                "20 千卡/100g",
                "300 千卡/100g",
                "150 千卡/100g",
                "20 千卡/100g",
                "100 千卡/100g",
                "50 千卡/100g",
                "290 千卡/100g",
                "80 千卡/100g",
                "240 千卡/100g",
                "200 千卡/100g",
                "250 千卡/100g",
                "80 千卡/100g",
                "40 千卡/100g",
                "220 千卡/100g",
                "30 千卡/100g",
                "120 千卡/100g",
                "300 千卡/100g",
                "150 千卡/100g",
                "50 千卡/100g",
                "80 千卡/100g",
                "100 千卡/100g",
                "200 千卡/100g",
                "150 千卡/100g",
                "120 千卡/100g",
                "150 千卡/100g",
                "50 千卡/100g",
                "216 千卡/100g",
                "500 千卡/100g",
                "52 千卡/100g",
                "100 千卡/100g",
                "310 千卡/100g",
                "30 千卡/100g",
                "250 千卡/100g",
                "150 千卡/100g",
                "250 千卡/100g",
                "20 千卡/100g",
                "250 千卡/100g",
                "27 千卡/100g",
                "253 千卡/100g"

        };

        for (int i = 0; i < 20; i++) {

            FoodItem item = new FoodItem();
            item.setFoodName(dishNames[i]);
            item.setCalorie(dishCalories[i]);
            recommendedFoodList.add(item);
        }
    }

    private void initAdapter() {
        adapter = new RecommendedFoodAdapter(this, recommendedFoodList);
        adapter.setOnItemClickListener(this);
        rvRecommendedFood.setAdapter(adapter);
    }

    @Override
    public void onItemClick(int position) {
        FoodItem item = recommendedFoodList.get(position);
        Intent intent = new Intent(RecommendedFoodActivity.this, FoodDetailActivity.class);
        intent.putExtra("foodIndex", position);
        startActivity(intent);
    }
}