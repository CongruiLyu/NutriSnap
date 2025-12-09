package com.example.foodidentrealtime;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodidentrealtime.FoodClassification.FoodRecord;
import com.example.foodidentrealtime.FoodClassification.FoodRecordDao;
import com.example.foodidentrealtime.FoodClassification.FoodDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NotepadActivity extends AppCompatActivity {
    private ImageView homepageview;
    private ImageView photographview;
    private ImageView recognizeview;
    private ImageView notepadview;
    private ImageView mineview;

    private RecyclerView recyclerView;
    private RecordAdapter adapter;
    private FoodRecordDao foodRecordDao;
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_notepad);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 初始化数据库和线程池
        FoodDatabase db = FoodDatabase.getDatabase(this);
        foodRecordDao = db.foodRecordDao();
        executorService = Executors.newSingleThreadExecutor();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecordAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        // 加载记录
        loadRecords();

        // 设置底部导航栏跳转
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        homepageview = findViewById(R.id.iv_homepage);
        homepageview.setOnClickListener(view -> {
            Intent intent = new Intent(NotepadActivity.this, MainActivity.class);
            startActivity(intent);
        });

        photographview = findViewById(R.id.iv_photograph);
        photographview.setOnClickListener(view -> {
            Intent intent = new Intent(NotepadActivity.this, PhotographActivity.class);
            startActivity(intent);
        });

        recognizeview = findViewById(R.id.iv_recognize);
        recognizeview.setOnClickListener(view -> {
            Intent intent = new Intent(NotepadActivity.this, RecognizeActivity.class);
            startActivity(intent);
        });

        mineview = findViewById(R.id.iv_mine);
        mineview.setOnClickListener(view -> {
            Intent intent = new Intent(NotepadActivity.this, MineActivity.class);
            startActivity(intent);
        });
    }

    private void loadRecords() {
        executorService.execute(() -> {
            List<FoodRecord> allRecords = foodRecordDao.getAllRecords();
            Map<String, List<FoodRecord>> recordsMap = new HashMap<>();
            for (FoodRecord record : allRecords) {
                if (!recordsMap.containsKey(record.getDate())) {
                    recordsMap.put(record.getDate(), new ArrayList<>());
                }
                recordsMap.get(record.getDate()).add(record);
            }

            List<RecordAdapter.RecordGroup> recordGroups = new ArrayList<>();
            for (String date : recordsMap.keySet()) {
                List<FoodRecord> records = recordsMap.get(date);
                float totalCalorie = 0;
                for (FoodRecord r : records) {
                    totalCalorie += r.getCalorie();
                }
                recordGroups.add(new RecordAdapter.RecordGroup(date, totalCalorie, records));
            }

            // 更新UI
            runOnUiThread(() -> {
                adapter.setRecordGroups(recordGroups);
                adapter.notifyDataSetChanged();
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}
