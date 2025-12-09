package com.example.foodidentrealtime.MineToolclass;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.foodidentrealtime.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;
public class DisplayActivity extends AppCompatActivity {

   //展示变量
    private LinearLayout linearLayoutContent;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        linearLayoutContent = findViewById(R.id.linearLayoutContent);
        sharedPreferences = getSharedPreferences("PostData", Context.MODE_PRIVATE);

        // 从 SharedPreferences 获取并显示保存的内容
        loadContent();



    }


    private void loadContent() {
        // 获取保存的内容数目
        int postCount = sharedPreferences.getInt("postCount", 0);

        for (int i = 0; i < postCount; i++) {
            String textContent = sharedPreferences.getString("postText_" + i, "");
            String imageUri = sharedPreferences.getString("postImage_" + i, "");

            // 创建显示项
            View postView = getLayoutInflater().inflate(R.layout.item_post, null);
            TextView textView = postView.findViewById(R.id.textViewPost);
            ImageView imageView = postView.findViewById(R.id.imageViewPost);
            Button deleteButton = postView.findViewById(R.id.buttonDelete);

            // 设置文本内容
            textView.setText(textContent);

            // 设置图片
            if (!imageUri.isEmpty()) {
                imageView.setVisibility(View.VISIBLE);
                Picasso.get().load(imageUri).into(imageView);
            } else {
                imageView.setVisibility(View.GONE);
            }

            // 设置删除按钮的点击事件
            int finalI = i;
            deleteButton.setOnClickListener(v -> deletePost(finalI ));

            // 将创建的布局添加到屏幕上
            linearLayoutContent.addView(postView);
        }
    }

    private void deletePost(int postIndex) {
        // 删除指定索引的内容
        SharedPreferences.Editor editor = sharedPreferences.edit();
        int postCount = sharedPreferences.getInt("postCount", 0);

        // 更新 postCount
        editor.putInt("postCount", postCount - 1);

        // 删除文本和图片
        editor.remove("postText_" + postIndex);
        editor.remove("postImage_" + postIndex);

        editor.apply();

        // 刷新显示内容
        linearLayoutContent.removeAllViews();
        loadContent();

        Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show();
    }

}