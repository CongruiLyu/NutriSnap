package com.example.foodidentrealtime.MainHomeToolClass.RecommendAndFood;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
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

    // 获取视图
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View gridItem = convertView;
        if (gridItem == null) {
            gridItem = LayoutInflater.from(context).inflate(R.layout.food_grid_item, parent, false);
        }

        // 设置食物图片和名称
        ImageView foodImage = gridItem.findViewById(R.id.foodImage);
        TextView foodName = gridItem.findViewById(R.id.foodName);

        FoodItem currentFood = foodList.get(position);
        // 根据图片名称获取资源 ID
        int imageResId = context.getResources().getIdentifier(currentFood.getPhotoName(), "drawable", context.getPackageName());
        if (imageResId != 0) {
            foodImage.setImageResource(imageResId);
        } else {
            foodImage.setImageResource(R.drawable.sample0); // 默认图片
        }
        foodName.setText(currentFood.getName());

        return gridItem;
    }
}

