package com.example.foodidentrealtime.MainHomeToolClass;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodidentrealtime.R;

import java.util.List;

public class RecommendedFoodAdapter extends RecyclerView.Adapter<RecommendedFoodAdapter.ViewHolder> {

    private Context mContext;
    private List<FoodItem> mData;
    private OnItemClickListener mListener;

    public RecommendedFoodAdapter(Context context, List<FoodItem> data) {
        this.mContext = context;
        this.mData = data;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.mListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_food, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FoodItem item = mData.get(position);
        holder.tvFoodName.setText(item.getFoodName());
        holder.tvFoodCalorie.setText(item.getCalorie());
        holder.itemView.setOnClickListener(v -> {
            if (mListener!= null) {
                mListener.onItemClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFoodName, tvFoodCalorie;

        public ViewHolder(@NonNull View view) {
            super(view);
            tvFoodName = view.findViewById(R.id.tv_food_name);
            tvFoodCalorie = view.findViewById(R.id.tv_food_calorie);
        }
    }
}
