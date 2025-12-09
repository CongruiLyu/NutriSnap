package com.example.foodidentrealtime.MineToolclass;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.foodidentrealtime.R;

public class EditInfoActivity extends AppCompatActivity {
    private EditText genderEditText, birthEditText, heightEditText, weightEditText, targetWeightEditText;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_info);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 初始化输入框和保存按钮
        genderEditText = findViewById(R.id.genderEditText);
        birthEditText = findViewById(R.id.birthEditText);
        heightEditText = findViewById(R.id.heightEditText);
        weightEditText = findViewById(R.id.weightEditText);
        targetWeightEditText = findViewById(R.id.targetWeightEditText);
        saveButton = findViewById(R.id.saveButton);

        // 保存按钮点击事件
        saveButton.setOnClickListener(v -> {
            // 获取输入的个人信息
            String gender = genderEditText.getText().toString();
            String birth = birthEditText.getText().toString();
            String height = heightEditText.getText().toString();
            String weight = weightEditText.getText().toString();
            String targetWeight = targetWeightEditText.getText().toString();

            // 创建Intent，将修改后的信息传递回MainActivity
            Intent resultIntent = new Intent();
            resultIntent.putExtra("gender", gender);
            resultIntent.putExtra("birth", birth);
            resultIntent.putExtra("height", height);
            resultIntent.putExtra("weight", weight);
            resultIntent.putExtra("targetWeight", targetWeight);
            setResult(RESULT_OK, resultIntent); // 设置返回结果
            finish(); // 关闭编辑页面
        });


    }
}