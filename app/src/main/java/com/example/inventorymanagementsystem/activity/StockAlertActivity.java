package com.example.inventorymanagementsystem.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.inventorymanagementsystem.R;
import com.example.inventorymanagementsystem.adapter.ProductAdapter;
import com.example.inventorymanagementsystem.database.DatabaseHelper;
import com.example.inventorymanagementsystem.model.Product;
import java.util.List;

public class StockAlertActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_alert);

        databaseHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadLowStockProducts();
    }

    private void loadLowStockProducts() {
        List<Product> lowStockProducts = databaseHelper.getLowStockProducts(5); // Threshold of 5
        adapter = new ProductAdapter(lowStockProducts, this);
        recyclerView.setAdapter(adapter);
    }
}