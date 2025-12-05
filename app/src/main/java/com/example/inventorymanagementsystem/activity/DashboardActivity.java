package com.example.inventorymanagementsystem.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.inventorymanagementsystem.R;
import com.example.inventorymanagementsystem.database.DatabaseHelper;

public class DashboardActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private TextView tvTotalProducts, tvLowStock, tvTotalValue;
    private CardView cvProducts, cvCategories, cvSuppliers, cvReports, cvAlerts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        databaseHelper = new DatabaseHelper(this);
        initializeViews();
        loadDashboardData();
        setupClickListeners();
    }

    private void initializeViews() {
        tvTotalProducts = findViewById(R.id.tvTotalProducts);
        tvLowStock = findViewById(R.id.tvLowStock);
        tvTotalValue = findViewById(R.id.tvTotalValue);

        cvProducts = findViewById(R.id.cvProducts);
        cvCategories = findViewById(R.id.cvCategories);
        cvSuppliers = findViewById(R.id.cvSuppliers);
        cvReports = findViewById(R.id.cvReports);
        cvAlerts = findViewById(R.id.cvAlerts);
    }

    private void loadDashboardData() {
        int totalProducts = databaseHelper.getTotalProductsCount();
        int lowStockCount = databaseHelper.getLowStockCount();
        double totalValue = databaseHelper.getTotalInventoryValue();

        tvTotalProducts.setText(String.valueOf(totalProducts));
        tvLowStock.setText(String.valueOf(lowStockCount));
        tvTotalValue.setText(String.format("$%.2f", totalValue));
    }

    private void setupClickListeners() {
        cvProducts.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });

        cvCategories.setOnClickListener(v -> {
            startActivity(new Intent(this, CategoryManagementActivity.class));
        });

//        cvSuppliers.setOnClickListener(v -> {
//            startActivity(new Intent(this, SupplierManagementActivity.class));
//        });
//
//        cvReports.setOnClickListener(v -> {
//            startActivity(new Intent(this, ReportsActivity.class));
//        });

        cvAlerts.setOnClickListener(v -> {
            startActivity(new Intent(this, StockAlertActivity.class));
        });
    }
}