package com.example.dclassicsbooks;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TrendingAdapter extends RecyclerView.Adapter<TrendingAdapter.ViewHolder> {
    private ArrayList<Integer> trendingImages;

    public TrendingAdapter(ArrayList<Integer> trendingImages) {
        this.trendingImages = trendingImages;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_trending, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.imgTrending.setImageResource(trendingImages.get(position));
    }

    @Override
    public int getItemCount() {
        return trendingImages.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgTrending;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgTrending = itemView.findViewById(R.id.imgTrending);
        }
    }
}