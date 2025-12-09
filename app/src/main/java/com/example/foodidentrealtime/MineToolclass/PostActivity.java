package com.example.foodidentrealtime.MineToolclass;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.foodidentrealtime.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
public class PostActivity extends AppCompatActivity {
    //发布变量
    private static final int PICK_IMAGE_REQUEST = 1;

    private EditText etTextContent;
    private Button btnSubmit, btnSelectImage;
    private ImageView ivSelectedImage;
    private String textContent, imageUri;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_post);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        etTextContent = findViewById(R.id.etTextContent);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        ivSelectedImage = findViewById(R.id.ivSelectedImage);
        sharedPreferences = getSharedPreferences("PostData", Context.MODE_PRIVATE);

        // 设置选择图片按钮的点击事件
        btnSelectImage.setOnClickListener(v -> selectImage());

        // 发布内容按钮点击事件
        btnSubmit.setOnClickListener(v -> {
            String inputText = etTextContent.getText().toString();
            if (!inputText.isEmpty() || imageUri != null) {
                // 保存内容到 SharedPreferences
                saveContent(inputText, imageUri);
                Toast.makeText(PostActivity.this, "内容发布成功", Toast.LENGTH_SHORT).show();

                // 跳转到展示页面
                Intent intent = new Intent(PostActivity.this, DisplayActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(PostActivity.this, "请至少输入文字或选择一张图片", Toast.LENGTH_SHORT).show();
            }
        });

    }


    // 选择图片方法
    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    // 处理图片选择结果
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri selectedImageUri = data.getData();
            imageUri = selectedImageUri.toString();

            // 在 ImageView 中显示选中的图片
            ivSelectedImage.setImageURI(selectedImageUri);
            ivSelectedImage.setVisibility(View.VISIBLE);
        }
    }

    // 保存发布的文字和图片
    private void saveContent(String textContent, String imageUri) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        int postCount = sharedPreferences.getInt("postCount", 0);

        // 保存文本和图片信息
        editor.putString("postText_" + postCount, textContent);
        editor.putString("postImage_" + postCount, imageUri);
        editor.putInt("postCount", postCount + 1);
        editor.apply();
    }

}