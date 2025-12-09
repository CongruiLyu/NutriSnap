package com.example.foodidentrealtime;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodidentrealtime.FoodClassification.FoodRecord;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.RecordViewHolder> {
    private List<RecordGroup> recordGroups;

    public RecordAdapter(List<RecordGroup> recordGroups) {
        this.recordGroups = recordGroups;
    }

    public void setRecordGroups(List<RecordGroup> recordGroups) {
        this.recordGroups = recordGroups;
    }

    @NonNull
    @Override
    public RecordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_record_group, parent, false);
        return new RecordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecordViewHolder holder, int position) {
        RecordGroup group = recordGroups.get(position);
        holder.dateTextView.setText(group.date);
        holder.totalCalorieTextView.setText("今日摄取的总热量为：" + group.totalCalorie + "千卡");

        // 动态添加食物记录
        holder.foodRecordsLayout.removeAllViews();
        for (FoodRecord record : group.records) {
            View foodView = LayoutInflater.from(holder.foodRecordsLayout.getContext()).inflate(R.layout.item_food_record, holder.foodRecordsLayout, false);
            TextView foodNameCalorie = foodView.findViewById(R.id.foodNameCalorie);
            foodNameCalorie.setText(record.getFoodName() + "   " + record.getCalorie() + "千卡");
            holder.foodRecordsLayout.addView(foodView);
        }
    }

    @Override
    public int getItemCount() {
        return recordGroups.size();
    }

    class RecordViewHolder extends RecyclerView.ViewHolder {
        TextView dateTextView;
        TextView totalCalorieTextView;
        LinearLayout foodRecordsLayout;

        RecordViewHolder(@NonNull View itemView) {
            super(itemView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            totalCalorieTextView = itemView.findViewById(R.id.totalCalorieTextView);
            foodRecordsLayout = itemView.findViewById(R.id.foodRecordsLayout);
        }
    }

    // 定义记录分组类
    public static class RecordGroup {
        String date;
        float totalCalorie;
        List<FoodRecord> records;

        public RecordGroup(String date, float totalCalorie, List<FoodRecord> records) {
            this.date = date;
            this.totalCalorie = totalCalorie;
            this.records = records;
        }
    }
}
