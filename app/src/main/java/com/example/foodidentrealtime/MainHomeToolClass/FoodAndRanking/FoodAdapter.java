package com.example.foodidentrealtime.MainHomeToolClass.FoodAndRanking;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;


import com.example.foodidentrealtime.R;

import java.util.List;

public class FoodAdapter extends BaseAdapter {
    private Context context;
    private List<FoodItem> foodList;

    public FoodAdapter(Context context, List<FoodItem> foodList) {
        this.context = context;
        this.foodList = foodList;
    }

    @Override
    public int getCount() {
        return foodList.size();
    }

    @Override
    public Object getItem(int position) {
        return foodList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_food, parent, false);
        }

        FoodItem foodItem = foodList.get(position);

        TextView foodNameTextView = convertView.findViewById(R.id.tv_food_name);
        TextView foodValueTextView = convertView.findViewById(R.id.tv_food_calorie);

        foodNameTextView.setText(foodItem.getName());
        foodValueTextView.setText(String.valueOf(foodItem.getValue()));

        return convertView;
    }
}

