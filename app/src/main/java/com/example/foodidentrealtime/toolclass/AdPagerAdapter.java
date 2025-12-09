package com.example.foodidentrealtime.toolclass;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.foodidentrealtime.R;

public class AdPagerAdapter extends RecyclerView.Adapter<AdPagerAdapter.AdViewHolder> {
    private int[] adImages; // 存放广告图片的数组

    public AdPagerAdapter(int[] adImages) {
        this.adImages = adImages;
    }

    @Override
    public AdViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ad_item, parent, false);
        return new AdViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AdViewHolder holder, int position) {
        holder.adImage.setImageResource(adImages[position % adImages.length]); // 使用模运算来循环广告图
    }

    @Override
    public int getItemCount() {
        return adImages.length; // 返回广告图的数量
    }

    public class AdViewHolder extends RecyclerView.ViewHolder {
        ImageView adImage;
        public AdViewHolder(View itemView) {
            super(itemView);
            adImage = itemView.findViewById(R.id.iv_ad_image);
        }
    }
}