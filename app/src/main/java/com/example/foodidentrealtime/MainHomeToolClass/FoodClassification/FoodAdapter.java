package com.example.foodidentrealtime.MainHomeToolClass.FoodClassification;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.ImageView;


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

    // 创建每个食物项的视图
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_food3, parent, false);
            holder = new ViewHolder();
            holder.foodImage = convertView.findViewById(R.id.food_image);
            holder.foodName = convertView.findViewById(R.id.food_name);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        FoodItem food = foodList.get(position);
        holder.foodName.setText(food.getName());

        // 根据图片名称获取资源ID
        int imageResId = context.getResources().getIdentifier(food.getPhotoName(), "drawable", context.getPackageName());
        if (imageResId != 0) {
            holder.foodImage.setImageResource(imageResId);
        } else {
            // 设置默认图片或处理未找到图片的情况
            holder.foodImage.setImageResource(R.drawable.sample0); // 确保有一个默认图片
        }

        return convertView;
    }

    static class ViewHolder {
        ImageView foodImage;
        TextView foodName;
    }
}

