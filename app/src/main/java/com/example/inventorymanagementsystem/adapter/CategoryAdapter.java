package com.example.inventorymanagementsystem.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inventorymanagementsystem.R;
import com.example.inventorymanagementsystem.model.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {
    private List<Category> categoryList;
    private Context context;
    private OnCategoryClickListener listener;

    public interface OnCategoryClickListener {
        void onCategoryClick(Category category);
        void onCategoryEdit(Category category);
        void onCategoryDelete(Category category);
    }

    public CategoryAdapter(List<Category> categoryList, Context context) {
        this.categoryList = categoryList != null ? categoryList : new ArrayList<>();
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Category category = categoryList.get(position);

        holder.tvCategoryName.setText(category.getName());
        holder.tvProductCount.setText(String.format("%d products", category.getProductCount()));

        // Set different icons based on category name or type
        setCategoryIcon(holder.ivCategoryIcon, category.getName());

        // Category click - view products in this category
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoryClick(category);
            }
        });

        // Edit button click
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoryEdit(category);
            }
        });

        // Delete button click
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoryDelete(category);
            }
        });
    }

    private void setCategoryIcon(ImageView imageView, String categoryName) {
        // Set different icons based on category name
        if (categoryName.toLowerCase().contains("electronic")) {
            imageView.setImageResource(R.drawable.ic_electronics);
        } else if (categoryName.toLowerCase().contains("cloth") || categoryName.toLowerCase().contains("fashion")) {
            imageView.setImageResource(R.drawable.ic_clothing);
        } else if (categoryName.toLowerCase().contains("book") || categoryName.toLowerCase().contains("stationery")) {
            imageView.setImageResource(R.drawable.ic_books);
        } else if (categoryName.toLowerCase().contains("food") || categoryName.toLowerCase().contains("grocery")) {
            imageView.setImageResource(R.drawable.ic_food);
        } else if (categoryName.toLowerCase().contains("sport") || categoryName.toLowerCase().contains("fitness")) {
            imageView.setImageResource(R.drawable.ic_sports);
        } else if (categoryName.toLowerCase().contains("beauty") || categoryName.toLowerCase().contains("cosmetic")) {
            imageView.setImageResource(R.drawable.ic_beauty);
        } else if (categoryName.toLowerCase().contains("home") || categoryName.toLowerCase().contains("furniture")) {
            imageView.setImageResource(R.drawable.ic_home);
        } else if (categoryName.toLowerCase().contains("toy") || categoryName.toLowerCase().contains("game")) {
            imageView.setImageResource(R.drawable.ic_toys);
        } else {
            imageView.setImageResource(R.drawable.ic_category_default);
        }
    }

    @Override
    public int getItemCount() {
        return categoryList != null ? categoryList.size() : 0;
    }

    public void setOnCategoryClickListener(OnCategoryClickListener listener) {
        this.listener = listener;
    }

    public void updateData(List<Category> newCategoryList) {
        this.categoryList = newCategoryList != null ? newCategoryList : new ArrayList<>();
        notifyDataSetChanged();
    }

    public void removeCategory(int position) {
        if (position >= 0 && position < categoryList.size()) {
            categoryList.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void addCategory(Category category) {
        categoryList.add(category);
        notifyItemInserted(categoryList.size() - 1);
    }

    public void updateCategory(int position, Category category) {
        if (position >= 0 && position < categoryList.size()) {
            categoryList.set(position, category);
            notifyItemChanged(position);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView ivCategoryIcon;
        public TextView tvCategoryName;
        public TextView tvProductCount;
        public ImageView btnEdit;
        public ImageView btnDelete;

        public ViewHolder(View view) {
            super(view);
            ivCategoryIcon = view.findViewById(R.id.ivCategoryIcon);
            tvCategoryName = view.findViewById(R.id.tvCategoryName);
            tvProductCount = view.findViewById(R.id.tvProductCount);
            btnEdit = view.findViewById(R.id.btnEdit);
            btnDelete = view.findViewById(R.id.btnDelete);
        }
    }
}