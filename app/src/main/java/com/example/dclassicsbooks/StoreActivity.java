package com.example.dclassicsbooks;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StoreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_store);

        ImageView btnMenu = findViewById(R.id.btnMenu);

        btnMenu.setOnClickListener(v -> {

            // GANTI ICON JADI CLOSE
            btnMenu.setImageResource(R.drawable.ic_close);

            View popupView = LayoutInflater.from(this)
                    .inflate(R.layout.menu_popup, null);

            PopupWindow popupWindow = new PopupWindow(
                    popupView,
                    350,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    true
            );

            popupWindow.setBackgroundDrawable(new ColorDrawable());

            popupWindow.showAsDropDown(btnMenu, 0, 10);

            // HOME
            LinearLayout menuHome = popupView.findViewById(R.id.menuHome);

            menuHome.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(StoreActivity.this, HomeScreen.class);
                startActivity(intent);

            });

// ALL BOOKS
            LinearLayout menuBooks = popupView.findViewById(R.id.menuBooks);

            menuBooks.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(StoreActivity.this, BooksActivity.class);
                startActivity(intent);

            });

// STORE
            LinearLayout menuStore = popupView.findViewById(R.id.menuStore);

            menuStore.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(StoreActivity.this, StoreActivity.class);
                startActivity(intent);

            });

// LOGOUT
            LinearLayout menuLogout = popupView.findViewById(R.id.menuLogout);

            menuLogout.setOnClickListener(view -> {

                popupWindow.dismiss();

                SessionManager.username = null;

                Intent intent = new Intent(StoreActivity.this, MainActivity.class);
                startActivity(intent);

                finish();
            });

            // SAAT POPUP DITUTUP
            popupWindow.setOnDismissListener(() -> {

                // BALIK KE HAMBURGER
                btnMenu.setImageResource(R.drawable.ic_hamburger);

            });

        });


        RecyclerView recyclerStore = findViewById(R.id.recyclerStore);
        recyclerStore.setLayoutManager(new LinearLayoutManager(this));
        recyclerStore.addItemDecoration(
                new VerticalSpaceItemDecoration(
                        (int)(12 * getResources().getDisplayMetrics().density)
                )
        );

        ArrayList<Store> stores = new ArrayList<>();

        stores.add(new Store(
                R.drawable.store1,
                "D'Classics Store Jakarta",
                "Jl. Sudirman No.10, Jakarta Pusat",
                "0811 9827 4792"
        ));

        stores.add(new Store(
                R.drawable.store2,
                "D'Classics Store Bandung",
                "Jl. Asia Afrika No.20, Bandung",
                "0822 7482 8274"
        ));

        stores.add(new Store(
                R.drawable.store3,
                "D'Classics Store Surabaya",
                "Jl. Tunjungan No.5, Surabaya",
                "0833 8201 3861"
        ));

        stores.add(new Store(
                R.drawable.store4,
                "D'Classics Store Medan",
                "Jl. Pemuda No.12, Medan",
                "0844 1782 9351"
        ));

        stores.add(new Store(
                R.drawable.store1,
                "D'Classics Store Medan",
                "Jl. Pemuda No. 12, Medan, Sumatera Utara",
                "0855 4294 7388"
        ));

        stores.add(new Store(
                R.drawable.store3,
                "D'Classics Store Kemang",
                "Jl. Kemang Raya No. 45 Jakarta Selatan, DKI Jakarta",
                "0866 2893 4729"
        ));

        StoreAdapter adapter = new StoreAdapter(this, stores);

        recyclerStore.setNestedScrollingEnabled(false);
        recyclerStore.setAdapter(adapter);
    }
}