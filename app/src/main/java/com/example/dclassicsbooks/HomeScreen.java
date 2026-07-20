package com.example.dclassicsbooks;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;
import androidx.core.view.WindowInsetsControllerCompat;

import android.view.LayoutInflater;
import android.widget.PopupWindow;
import android.graphics.drawable.ColorDrawable;


public class HomeScreen extends AppCompatActivity {

    RecyclerView recyclerBooks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_screen);

        TextView txtHello = findViewById(R.id.txtHello);

        txtHello.setText("Hello, " + SessionManager.username + "!");

        recyclerBooks = findViewById(R.id.recyclerBooks);

        ArrayList<Book> list = new ArrayList<>();
        list.add(new Book(R.drawable.a_man_called_ove,
                R.drawable.a_man_called_ove_details,
                "A Man Called Ove",
                "Fredrik Backman",
                "Rp 205.000",
                "Fiction",
                "Ove is a grumpy yet principled man who has lost his sense of purpose after the death of his wife. His strict routines and short temper keep people at a distance until new neighbors unexpectedly enter his life. Through a series of heartfelt and often humorous encounters, Ove slowly reconnects with the world around him. The story explores grief, love, and the quiet ways people save each other.",
                "Fredrik Backman is a Swedish author known for his engaging and emotional novels. His writing blends humor with meaningful themes about relationships and daily life. His works have gained international recognition."));
        list.add(new Book(R.drawable.atomic_habits,
                R.drawable.atomic_habits_details,
                "Atomic Habits",
                "James Clear",
                "Rp 315.000",
                "Non-Fiction",
                "This book explains how small habits can lead to remarkable results over time. It provides practical strategies to build good habits and break bad ones. By focusing on systems instead of goals, it helps create lasting change. The book emphasizes consistency and gradual improvement.",
                "James Clear is an author and speaker focused on habits, decision making, and continuous improvement. His work combines scientific research with practical advice, helping readers achieve long-term success in life."));
        list.add(new Book(R.drawable.a_separate_peace,
                R.drawable.a_separate_peace_details,
                "A Separate Peace",
                "John Knowles",
                "Rp 199.000",
                "Non-Fiction",
                "Set at a boys boarding school during World War II, the story follows Gene and his charismatic friend Phineas. Their friendship is tested by jealousy, competition, and unspoken tensions. A tragic incident changes both of their lives, forcing Gene to confront his inner conflicts. The novel explores themes of innocence, identity, and the darker sides of human nature.",
                "John Knowles was an American author best known for his novel A Separate Peace. His writing reflects themes of youth, friendship, and inner conflict. His work remains widely studied in schools and literature programs."));
        list.add(new Book(R.drawable.thinking_fast_and_slow,
                R.drawable.thinking_fast_and_slow_details,
                "Thinking, Fast and Slow",
                "Daniel Kahneman",
                "Rp 218.000",
                "Non-Fiction",
                "This book explains how the human mind works through two systems: fast, intuitive thinking and slow, deliberate reasoning. It reveals common biases and errors that affect decision-making. Through research and real-life examples, it shows how these systems shape our judgments. The book helps readers think more critically and make better choices.",
                "Daniel Kahneman was a psychologist and Nobel Prize laureate in Economics. He is known for his work on behavioral economics and decision making, which influenced psychology, economics, and public policy worldwide."));

        BookAdapter adapter = new BookAdapter(HomeScreen.this, list);

        recyclerBooks.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        recyclerBooks.setAdapter(adapter);

        ViewPager2 viewPager = findViewById(R.id.viewPagerStore);
        ImageView btnNext = findViewById(R.id.btnNext);
        ImageView btnPrev = findViewById(R.id.btnPrev);

        List<StoreGroup> storeList = new ArrayList<>();

        storeList.add(new StoreGroup(
                R.drawable.store1, "D'Classics Store Jakarta", "Jl. Sudirman No. 10, Jakarta Pusat, DKI Jakarta", "0811 9827 4792",
                R.drawable.store3, "D'Classics Store Surabaya", "Jl. Tunjungan No. 5, Surabaya, Jawa Timur", "0833 8201 3861"
        ));

        storeList.add(new StoreGroup(
                R.drawable.store2, "D’Classics Store Bandung", "Jl. Asia Afrika No. 20, Bandung, Jawa Barat", "0822 7482 8274",
                R.drawable.store4, "D’Classics Store Medan", "Jl. Pemuda No. 12, Medan, Sumatera Utara", "0855 4294 7388"
        ));

        StorePageAdapter sAdapter = new StorePageAdapter(storeList);
        viewPager.setAdapter(sAdapter);

        btnNext.setOnClickListener(v -> {
            int pos = viewPager.getCurrentItem();
            if (pos < storeList.size() - 1) {
                viewPager.setCurrentItem(pos + 1);
            }
        });

        btnPrev.setOnClickListener(v -> {
            int pos = viewPager.getCurrentItem();
            if (pos > 0) {
                viewPager.setCurrentItem(pos - 1);
            }
        });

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

                Intent intent = new Intent(HomeScreen.this, HomeScreen.class);
                startActivity(intent);

            });

// ALL BOOKS
            LinearLayout menuBooks = popupView.findViewById(R.id.menuBooks);

            menuBooks.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(HomeScreen.this, BooksActivity.class);
                startActivity(intent);

            });

// STORE
            LinearLayout menuStore = popupView.findViewById(R.id.menuStore);

            menuStore.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(HomeScreen.this, StoreActivity.class);
                startActivity(intent);

            });

// LOGOUT
            LinearLayout menuLogout = popupView.findViewById(R.id.menuLogout);

            menuLogout.setOnClickListener(view -> {

                popupWindow.dismiss();

                SessionManager.username = null;

                Intent intent = new Intent(HomeScreen.this, MainActivity.class);
                startActivity(intent);

                finish();
            });

            // SAAT POPUP DITUTUP
            popupWindow.setOnDismissListener(() -> {

                // BALIK KE HAMBURGER
                btnMenu.setImageResource(R.drawable.ic_hamburger);

            });

        });

        Window window = getWindow();

        WindowCompat.setDecorFitsSystemWindows(window, false);

        window.setStatusBarColor(Color.TRANSPARENT);


        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(window, window.getDecorView());

        controller.setAppearanceLightStatusBars(true);


    }
}