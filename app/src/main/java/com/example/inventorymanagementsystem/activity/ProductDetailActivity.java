package com.example.inventorymanagementsystem.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.inventorymanagementsystem.R;
import com.example.inventorymanagementsystem.database.DatabaseHelper;
import com.example.inventorymanagementsystem.model.Product;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class ProductDetailActivity extends AppCompatActivity {
    private EditText etName, etDescription, etQuantity, etPrice, etCategory;
    private Button btnUpdate, btnDelete, btnSelectImage;
    private ImageView ivProductImage;
    private DatabaseHelper databaseHelper;
    private Product product;
    private String currentImagePath = "";

    private static final int PICK_IMAGE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        databaseHelper = new DatabaseHelper(this);

        // Initialize views
        etName = findViewById(R.id.etName);
        etDescription = findViewById(R.id.etDescription);
        etQuantity = findViewById(R.id.etQuantity);
        etPrice = findViewById(R.id.etPrice);
        etCategory = findViewById(R.id.etCategory);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        ivProductImage = findViewById(R.id.ivProductImage);

        // Get product ID from intent
        int productId = getIntent().getIntExtra("PRODUCT_ID", -1);
        if (productId != -1) {
            product = databaseHelper.getProductById(productId);
            if (product != null) {
                displayProductDetails();
            }
        }

        // Set click listeners
        btnSelectImage.setOnClickListener(v -> selectImage());
        btnUpdate.setOnClickListener(v -> updateProduct());
        btnDelete.setOnClickListener(v -> deleteProduct());
    }

    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                ivProductImage.setImageBitmap(bitmap);

                // Save image to internal storage and get path
                currentImagePath = saveImageToInternalStorage(bitmap);
                Toast.makeText(this, "Image selected successfully!", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String saveImageToInternalStorage(Bitmap bitmap) {
        String imagesDir = getFilesDir() + "/product_images";
        File directory = new File(imagesDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String imageName = "product_" + System.currentTimeMillis() + ".jpg";
        File imageFile = new File(directory, imageName);

        try (FileOutputStream out = new FileOutputStream(imageFile)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out);
            return imageFile.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    private void displayProductDetails() {
        etName.setText(product.getName());
        etDescription.setText(product.getDescription());
        etQuantity.setText(String.valueOf(product.getQuantity()));
        etPrice.setText(String.valueOf(product.getPrice()));
        etCategory.setText(product.getCategory());

        // Load product image if exists
        if (product.getImagePath() != null && !product.getImagePath().isEmpty()) {
            currentImagePath = product.getImagePath();
            File imgFile = new File(product.getImagePath());
            if (imgFile.exists()) {
                Bitmap bitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                ivProductImage.setImageBitmap(bitmap);
            } else {
                ivProductImage.setImageResource(R.drawable.ic_default_product);
            }
        } else {
            ivProductImage.setImageResource(R.drawable.ic_default_product);
        }
    }

    private void updateProduct() {
        String name = etName.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String category = etCategory.getText().toString().trim();

        if (name.isEmpty() || description.isEmpty() || quantityStr.isEmpty() || priceStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        product.setName(name);
        product.setDescription(description);
        product.setQuantity(Integer.parseInt(quantityStr));
        product.setPrice(Double.parseDouble(priceStr));
        product.setCategory(category);

        // Update image path only if a new image was selected
        if (!currentImagePath.isEmpty()) {
            product.setImagePath(currentImagePath);
        }

        int result = databaseHelper.updateProduct(product);
        if (result > 0) {
            Toast.makeText(this, "Product updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to update product", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteProduct() {
        // Delete the product image file if it exists
        if (product.getImagePath() != null && !product.getImagePath().isEmpty()) {
            File imageFile = new File(product.getImagePath());
            if (imageFile.exists()) {
                imageFile.delete();
            }
        }

        databaseHelper.deleteProduct(product.getId());
        Toast.makeText(this, "Product deleted successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}