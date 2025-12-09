package com.example.foodidentrealtime;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.foodidentrealtime.MineToolclass.BmiCalculatorActivity;
import com.example.foodidentrealtime.MineToolclass.DisplayActivity;
import com.example.foodidentrealtime.MineToolclass.EditInfoActivity;
import com.example.foodidentrealtime.MineToolclass.PostActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class MineActivity extends AppCompatActivity {

//以下是减肥建议对应的代码
// BMI 范围和对应的减肥建议
String[] bmiRanges = {
        "BMI < 16.0", "16.0 - 16.9", "17.0 - 18.4", "18.5 - 18.9", "19.0 - 21.9",
        "22.0 - 24.9", "25.0 - 27.9", "28.0 - 29.9", "30.0 - 34.9", "BMI ≥ 35.0"
};

    String[] suggestions = {
            "BMI < 16.0: 极度消瘦，建议尽快就医，并在专业营养师指导下制定合理的增重计划。",
            "16.0 - 16.9: 严重消瘦，建议增加高热量、富含蛋白质的食物，并保持适度运动。",
            "17.0 - 18.4: 较为消瘦，建议增加营养摄入，避免过度节食，保持规律作息。",
            "18.5 - 18.9: 偏瘦，建议增加健康脂肪的摄入，如坚果和植物油。",
            "19.0 - 21.9: 健康体重，保持良好的饮食和运动习惯，避免暴饮暴食。",
            "22.0 - 24.9: 健康体重，继续维持现有饮食和运动习惯，增加有氧运动。",
            "25.0 - 27.9: 轻度超重，减少高热量、高糖食品的摄入，增加日常运动。",
            "28.0 - 29.9: 超重，控制饮食，减少油腻食物，多进行有氧运动，如快走、跑步。",
            "30.0 - 34.9: 肥胖，建议尽快寻求专业的减肥建议，结合饮食控制和运动方案。",
            "BMI ≥ 35.0: 严重肥胖，建议尽早就医，进行全面的健康评估并制定个性化减肥方案。"
    };



    //以下是底部导航栏的变量名
    private ImageView homepageview;
    private ImageView photographview;
    private ImageView recognizeview;
    private ImageView notepadview;
    private ImageView mineview;

   //以下是个人信息的变量名
    private TextView genderText, birthText, heightText, weightText, targetWeightText;
    private Button editButton;

//以下是发布页面和跳转页面按钮的变量
    private ImageView btnPostContent, btnViewContent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mine);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

          //以下是个人减肥建议的代码
        ImageView bmiButton = findViewById(R.id.bmi_button);
        bmiButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 点击按钮后跳转到计算 BMI 界面
                Intent intent = new Intent(MineActivity.this, BmiCalculatorActivity.class);
                startActivity(intent);
            }
        });

  //以下是发布页面和展示页面的代码
        btnPostContent = findViewById(R.id.btnPostContent);
        btnViewContent = findViewById(R.id.btnViewContent);

        // 点击发布内容按钮
        btnPostContent.setOnClickListener(v -> {
            Intent intent = new Intent(MineActivity.this, PostActivity.class);
            startActivity(intent);
        });

        // 点击展示内容按钮
        btnViewContent.setOnClickListener(v -> {
            Intent intent = new Intent(MineActivity.this, DisplayActivity.class);
            startActivity(intent);
        });



//以下是个人信息的代码
        genderText = findViewById(R.id.genderText);
        birthText = findViewById(R.id.birthText);
        heightText = findViewById(R.id.heightText);
        weightText = findViewById(R.id.weightText);
        targetWeightText = findViewById(R.id.targetWeightText);
        editButton = findViewById(R.id.editButton);

        // 从SharedPreferences加载保存的个人信息
        loadUserInfo();

        // 点击按钮跳转到修改个人信息页面
        editButton.setOnClickListener(v -> {
            Intent intent = new Intent(MineActivity.this, EditInfoActivity.class);
            startActivityForResult(intent, 1); // 获取返回的数据
        });




//1这是为底部导航栏设置的代码
        //从我的页面跳转到首页
        homepageview=findViewById(R.id.iv_homepage);
        homepageview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MineActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });
        //从我的页面跳转到拍摄
        photographview=findViewById(R.id.iv_photograph);
        photographview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MineActivity.this,PhotographActivity.class);
                startActivity(intent);
            }
        });
        //从我的页面跳转到识别
        recognizeview=findViewById(R.id.iv_recognize);
        recognizeview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MineActivity.this, RecognizeActivity.class);
                startActivity(intent);
            }
        });
        //从我的页面跳转到记录
        notepadview=findViewById(R.id.iv_notepad);
        notepadview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MineActivity.this, NotepadActivity.class);
                startActivity(intent);
            }
        });
       /* mineview=findViewById(R.id.iv_mine);
        mineview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MineActivity.this, MineActivity.class);
                startActivity(intent);
            }
        });*/
//1---


    }


    // 从SharedPreferences加载个人信息
    private void loadUserInfo() {
        SharedPreferences sharedPreferences = getSharedPreferences("user_info", MODE_PRIVATE);
        String gender = sharedPreferences.getString("gender", "未设置");
        String birth = sharedPreferences.getString("birth", "未设置");
        String height = sharedPreferences.getString("height", "未设置");
        String weight = sharedPreferences.getString("weight", "未设置");
        String targetWeight = sharedPreferences.getString("targetWeight", "未设置");

        // 显示个人信息
        genderText.setText(gender);
        birthText.setText(birth);
        heightText.setText(height);
        weightText.setText(weight);
        targetWeightText.setText(targetWeight);
    }

    // 接收来自 EditInfoActivity 的返回结果
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            // 获取修改后的信息
            String gender = data.getStringExtra("gender");
            String birth = data.getStringExtra("birth");
            String height = data.getStringExtra("height");
            String weight = data.getStringExtra("weight");
            String targetWeight = data.getStringExtra("targetWeight");

            // 保存新的信息到SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("user_info", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("gender", gender);
            editor.putString("birth", birth);
            editor.putString("height", height);
            editor.putString("weight", weight);
            editor.putString("targetWeight", targetWeight);
            editor.apply(); // 提交修改

            // 更新主页面的显示
            loadUserInfo();
        }
    }

}