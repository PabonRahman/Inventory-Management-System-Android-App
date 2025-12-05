package com.example.inventorymanagementsystem.activity;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inventorymanagementsystem.R;
import com.example.inventorymanagementsystem.adapter.CategoryAdapter;
import com.example.inventorymanagementsystem.database.DatabaseHelper;
import com.example.inventorymanagementsystem.model.Category;
import java.util.List;

public class CategoryManagementActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CategoryAdapter adapter;
    private DatabaseHelper databaseHelper;
    private EditText etCategoryName;
    private Button btnAddCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_management);

        databaseHelper = new DatabaseHelper(this);
        initializeViews();
        loadCategories();
    }

    private void initializeViews() {
        recyclerView = findViewById(R.id.recyclerView);
        etCategoryName = findViewById(R.id.etCategoryName);
        btnAddCategory = findViewById(R.id.btnAddCategory);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAddCategory.setOnClickListener(v -> addCategory());
    }

    private void loadCategories() {
        List<Category> categories = databaseHelper.getAllCategories();
        adapter = new CategoryAdapter(categories, this);
        recyclerView.setAdapter(adapter);

        // Set up click listeners
        adapter.setOnCategoryClickListener(new CategoryAdapter.OnCategoryClickListener() {
            @Override
            public void onCategoryClick(Category category) {
                // View products in this category
                Toast.makeText(CategoryManagementActivity.this,
                        "Viewing products in: " + category.getName(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCategoryEdit(Category category) {
                showEditCategoryDialog(category);
            }

            @Override
            public void onCategoryDelete(Category category) {
                showDeleteCategoryDialog(category);
            }
        });
    }

    private void addCategory() {
        String categoryName = etCategoryName.getText().toString().trim();
        if (categoryName.isEmpty()) {
            Toast.makeText(this, "Please enter category name", Toast.LENGTH_SHORT).show();
            return;
        }

        Category category = new Category(categoryName);
        long result = databaseHelper.addCategory(category);
        if (result != -1) {
            Toast.makeText(this, "Category added successfully!", Toast.LENGTH_SHORT).show();
            etCategoryName.setText("");
            loadCategories(); // Refresh list
        } else {
            Toast.makeText(this, "Failed to add category", Toast.LENGTH_SHORT).show();
        }
    }

    private void showEditCategoryDialog(Category category) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Category");

        final EditText input = new EditText(this);
        input.setText(category.getName());
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newName = input.getText().toString().trim();
            if (!newName.isEmpty()) {
                category.setName(newName);
                databaseHelper.updateCategory(category);
                loadCategories(); // Refresh list
                Toast.makeText(this, "Category updated!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void showDeleteCategoryDialog(Category category) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Category")
                .setMessage("Are you sure you want to delete '" + category.getName() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseHelper.deleteCategory(category.getId());
                    loadCategories(); // Refresh list
                    Toast.makeText(this, "Category deleted!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCategories(); // Refresh when returning to activity
    }
}