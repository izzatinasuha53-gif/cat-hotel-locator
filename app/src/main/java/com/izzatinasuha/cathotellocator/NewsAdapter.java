package com.izzatinasuha.cathotellocator;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {

    private List<NewsItem> newsList;

    public NewsAdapter(List<NewsItem> newsList) {
        this.newsList = newsList;
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_news, parent, false);
        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        NewsItem news = newsList.get(position);

        holder.tvTitle.setText(news.getTitle());
        holder.tvContent.setText(news.getContent());
        holder.tvCategory.setText(news.getCategory());
        holder.tvDate.setText(news.getDate());

        // Set category color
        int color = getCategoryColor(news.getCategory());
        holder.tvCategory.setBackgroundColor(color);
    }

    @Override
    public int getItemCount() {
        return newsList.size();
    }

    private int getCategoryColor(String category) {
        switch (category.toLowerCase()) {
            case "opening": return Color.parseColor("#4CAF50");
            case "promotion": return Color.parseColor("#FF9800");
            case "health tips": return Color.parseColor("#2196F3");
            case "services": return Color.parseColor("#9C27B0");
            case "safety": return Color.parseColor("#F44336");
            default: return Color.parseColor("#FF6B9D");
        }
    }

    static class NewsViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvCategory, tvDate;

        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}