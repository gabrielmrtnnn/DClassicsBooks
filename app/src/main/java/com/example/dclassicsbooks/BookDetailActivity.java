package com.example.dclassicsbooks;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class BookDetailActivity extends AppCompatActivity {

    ImageView imgBookDetail, btnBack, btnWishlist;
    TextView txtBookTitle, txtBookAuthor, txtBookPrice, txtGenre, txtDescription, txtAboutAuthor;
    EditText inputAddress, inputPhone;
    Button btnOrder;

    boolean isWishlist = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);
        Dialog dialog = new Dialog(this);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setLayout(
                (int)(getResources().getDisplayMetrics().widthPixels * 0.9),
                LinearLayout.LayoutParams.WRAP_CONTENT
        );

        imgBookDetail = findViewById(R.id.imgBookDetail);
        btnBack = findViewById(R.id.btnBack);
        btnWishlist = findViewById(R.id.btnWishlist);

        txtBookTitle = findViewById(R.id.txtBookTitle);
        txtBookAuthor = findViewById(R.id.txtBookAuthor);
        txtBookPrice = findViewById(R.id.txtBookPrice);
        txtGenre = findViewById(R.id.txtGenre);
        txtDescription = findViewById(R.id.txtDescription);
        txtAboutAuthor = findViewById(R.id.txtAboutAuthor);

        inputAddress = findViewById(R.id.inputAddress);
        inputPhone = findViewById(R.id.inputPhone);
        btnOrder = findViewById(R.id.btnOrder);

        int image = getIntent().getIntExtra("detailImage", 0);
        String title = getIntent().getStringExtra("title");
        String author = getIntent().getStringExtra("author");
        String price = getIntent().getStringExtra("price");
        String genre = getIntent().getStringExtra("genre");
        String description = getIntent().getStringExtra("description");
        String authorDescription = getIntent().getStringExtra("authorDescription");

        if (image != 0) {
            imgBookDetail.setImageResource(image);
        }

        txtBookTitle.setText(title);
        txtBookAuthor.setText(
                "by " + author);
        txtBookPrice.setText(price);

        if (genre != null) {
            txtGenre.setText(genre);
        } else {
            txtGenre.setText("Classic");
        }

        txtDescription.setText(description);
        txtAboutAuthor.setText(authorDescription);

        btnBack.setOnClickListener(v -> finish());

        btnWishlist.setOnClickListener(v -> {
            isWishlist = !isWishlist;

            if (isWishlist) {
                btnWishlist.setImageResource(R.drawable.ic_star_filled);
                Toast.makeText(this, "Added to wishlist", Toast.LENGTH_SHORT).show();
            } else {
                btnWishlist.setImageResource(R.drawable.ic_star_outline);
                Toast.makeText(this, "Removed from wishlist", Toast.LENGTH_SHORT).show();
            }
        });

        btnOrder.setOnClickListener(v -> {
            String address = inputAddress.getText().toString().trim();
            String phone = inputPhone.getText().toString().trim();

            // Validation: Empty Fields
            if (TextUtils.isEmpty(address)) {
                inputAddress.setError("Please enter your username.");
                inputAddress.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(phone)) {
                inputPhone.setError("Please enter your phone number.");
                inputPhone.requestFocus();
                return;
            }

            // Validation: Numeric Phone Number
            if (!TextUtils.isDigitsOnly(phone)) {
                inputPhone.setError("Phone number must be digits only.");
                inputPhone.requestFocus();
                return;
            }

            // Success: Show confirmation and redirect
            dialog.setContentView(R.layout.layout_order_success);
            dialog.setCancelable(false);

            Button btnOk = dialog.findViewById(R.id.btnOk);

            btnOk.setOnClickListener(v2 -> {
                dialog.dismiss();
                inputAddress.setText("");
                inputPhone.setText("");
            });

            dialog.show();
        });
    }
}