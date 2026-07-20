package com.example.dclassicsbooks;

import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class BooksActivity extends AppCompatActivity {

    RecyclerView recyclerBooks;
    ViewPager2 viewPagerTrending;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_books);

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

                Intent intent = new Intent(BooksActivity.this, HomeScreen.class);
                startActivity(intent);

            });

// ALL BOOKS
            LinearLayout menuBooks = popupView.findViewById(R.id.menuBooks);

            menuBooks.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(BooksActivity.this, BooksActivity.class);
                startActivity(intent);

            });

// STORE
            LinearLayout menuStore = popupView.findViewById(R.id.menuStore);

            menuStore.setOnClickListener(view -> {

                popupWindow.dismiss();

                Intent intent = new Intent(BooksActivity.this, StoreActivity.class);
                startActivity(intent);

            });

// LOGOUT
            LinearLayout menuLogout = popupView.findViewById(R.id.menuLogout);

            menuLogout.setOnClickListener(view -> {

                popupWindow.dismiss();

                SessionManager.username = null;

                Intent intent = new Intent(BooksActivity.this, MainActivity.class);
                startActivity(intent);

                finish();
            });

            // SAAT POPUP DITUTUP
            popupWindow.setOnDismissListener(() -> {

                // BALIK KE HAMBURGER
                btnMenu.setImageResource(R.drawable.ic_hamburger);

            });

        });


        TabLayout tabLayout = findViewById(R.id.tabLayout);

        tabLayout.addTab(tabLayout.newTab().setText("Fiction"));
        tabLayout.addTab(tabLayout.newTab().setText("Non-Fiction"));

        recyclerBooks = findViewById(R.id.recyclerBooks);


        recyclerBooks.setItemViewCacheSize(20);

        recyclerBooks.setLayoutManager(
                new GridLayoutManager(this, 2)
        );

        recyclerBooks.addItemDecoration(new RecyclerView.ItemDecoration() {

            @Override
            public void getItemOffsets(Rect outRect, View view,
                                       RecyclerView parent,
                                       RecyclerView.State state) {

                int spacing = 24;

                int position = parent.getChildAdapterPosition(view);
                int column = position % 2;

                outRect.left = spacing - column * spacing / 2;
                outRect.right = (column + 1) * spacing / 2;

                if(position >= 2) {
                    outRect.top = spacing;
                }
            }
        });



        viewPagerTrending = findViewById(R.id.viewPagerTrending);

        // Data untuk Carousel (Gambar/Layout Trending)
        ArrayList<Integer> trendingImages = new ArrayList<>();
        trendingImages.add(R.drawable.trending_books1);
        trendingImages.add(R.drawable.trending_books2);
        trendingImages.add(R.drawable.trending_books3);
        trendingImages.add(R.drawable.trending_books4);

        // Pasang Adapter untuk Carousel
        TrendingAdapter trendingAdapter = new TrendingAdapter(trendingImages);
        viewPagerTrending.setAdapter(trendingAdapter);

        // Efek mengintip (Preview kartu berikutnya)
        viewPagerTrending.setOffscreenPageLimit(3);
        viewPagerTrending.setPadding(60, 0, 60, 0);

        ArrayList<Book> fictionList = new ArrayList<>();
        ArrayList<Book> nonFictionList = new ArrayList<>();

        fictionList.add(new Book(
                R.drawable.pulang,
                R.drawable.pulang_details,
                "Pulang",
                "Tere Liye",
                "Rp 95.000",
                "Fiction",
                "Pulang (2015) is a thrilling action-drama novel following Bujang, also known as Si Babi Hutan, on his journey through the dangerous world of the shadow economy. The story, which combines high-stakes adventure with deep reflections on life, family, and letting go of past traumas, centers on finding one's way back home—physically and spiritually.",
                "Tere Liye is the pen name of Darwis, a highly productive and popular Indonesian author born on May 21, 1979, in Lahat, South Sumatra. Known for writing in various genres, including romance, fantasy, action, and economics."
        ));

        fictionList.add(new Book(
                R.drawable.a_man_called_ove,
                R.drawable.a_man_called_ove_details,
                "A Man Called Ove",
                "Fredrick Backman",
                "Rp 205.000",
                "Fiction",
                "Ove is a grumpy yet principled man who has lost his sense of purpose after the death of his wife. His strict routines and short temper keep people at a distance until new neighbors unexpectedly enter his life. Through a series of heartfelt and often humorous encounters, Ove slowly reconnects with the world around him. The story explores grief, love, and the quiet ways people save each other.",
                "Fredrik Backman is a Swedish author known for his engaging and emotional novels. His writing blends humor with meaningful themes about relationships and daily life. His works have gained international recognition."

        ));

        fictionList.add(new Book(
                R.drawable.a_separate_peace,
                R.drawable.a_separate_peace_details,
                "A Separate Peace",
                "John Knowles",
                "Rp 199.000",
                "Fiction",
                "Set at a boys boarding school during World War II, the story follows Gene and his charismatic friend Phineas. Their friendship is tested by jealousy, competition, and unspoken tensions. A tragic incident changes both of their lives, forcing Gene to confront his inner conflicts. The novel explores themes of innocence, identity, and the darker sides of human nature.",
                "John Knowles was an American author best known for his novel A Separate Peace. His writing reflects themes of youth, friendship, and inner conflict. His work remains widely studied in schools and literature programs."
        ));

        fictionList.add(new Book(
                R.drawable.perahu_kertas,
                R.drawable.perahu_kertas_details,
                "Perahu Kertas",
                "Dee Lestari",
                "Rp 125.000",
                "Fiction",
                "This novel follows Kugy and Keenan, two young people with dreams that don’t always align with reality. As they navigate love, friendship, and personal ambition, they are forced to make difficult choices about their future. Their journey is filled with emotional highs and lows, shaped by timing and circumstance. Perahu Kertas beautifully captures the complexity of finding one’s true path.",
                "Dee Lestari is an Indonesian writer and musician known for her poetic storytelling style. Her novels often explore themes of love, identity, and personal growth. She has built a strong readership in Indonesia and beyond."
        ));

        fictionList.add(new Book(
                R.drawable.critical_eleven,
                R.drawable.critical_eleven_details,
                "Critical Eleven",
                "Ika Natassa",
                "Rp 185.000",
                "Fiction",
                "The story follows Ale and Anya, a couple whose relationship is shaped by love, loss, and life-altering events. The title refers to the “critical eleven minutes” in aviation that determine the success of a flight—mirroring key moments in their lives. As they navigate grief and healing, their bond is tested in profound ways. The novel explores how love endures through hardship.",
                "Ika Natassa is an Indonesian author known for her contemporary romance novels. Her stories focus on modern relationships and emotional journeys. Several of her works have been adapted into films."
        ));

        fictionList.add(new Book(
                R.drawable.the_fortune_men,
                R.drawable.the_fortune_men_details,
                "The Fortune Men",
                "Nadifa Mohamed",
                "Rp 196.000",
                "Fiction",
                "Based on a true story, the novel centers on Mahmood Mattan, a Somali seaman wrongfully accused of murder in 1950s Cardiff. As he faces a flawed justice system, his life and identity are deeply examined. The narrative highlights themes of racism, injustice, and resilience. It offers a powerful portrayal of a man caught in circumstances beyond his control.",
                "Nadifa Mohamed is a Somali-British writer known for her historical fiction. Her work often highlights themes of identity, injustice, and marginalized voices. She has received critical acclaim for her powerful storytelling."
        ));

        nonFictionList.add(new Book(
                R.drawable.thinking_fast_and_slow,
                R.drawable.thinking_fast_and_slow_details,
                "Thinking, Fast and Slow",
                "Daniel Kahneman",
                "Rp 218.000",
                "Non-Fiction",
                "This book explains how the human mind works through two systems: fast, intuitive thinking and slow, deliberate reasoning. It reveals common biases and errors that affect decision-making. Through research and real-life examples, it shows how these systems shape our judgments. The book helps readers think more critically and make better choices.",
                "Daniel Kahneman was a psychologist and Nobel Prize laureate in Economics. He is known for his work on behavioral economics and decision making, which influenced psychology, economics, and public policy worldwide."
        ));

        nonFictionList.add(new Book(
                R.drawable.filosofi_teras,
                R.drawable.filosofi_teras_details,
                "Filosofi Teras",
                "Henry Manampiring",
                "Rp 125.000",
                "Non-Fiction",
                "This book introduces Stoic philosophy in a simple and practical way for modern life. It teaches readers how to manage emotions, deal with negative thoughts, and focus on what can be controlled. Using relatable examples, it shows how Stoicism can reduce anxiety. The book encourages a calmer and more rational mindset.",
                "Henry Manampiring is an Indonesian writer who popularized Stoicism in Indonesia. His work focuses on practical philosophy for daily life, helping readers manage emotions, think clearly, and develop a resilient mindset."
        ));

        nonFictionList.add(new Book(
                R.drawable.kamu_gak_sendiri,
                R.drawable.kamu_gak_sendiri_details,
                "Kamu Gak Sendiri",
                "Syahid Muhammad",
                "Rp 115.000",
                "Non-Fiction",
                "This book delivers comforting messages for readers who feel lost, anxious, or alone. Through short reflections and relatable stories, it reassures readers that their struggles are valid. It encourages self-acceptance and emotional healing. The book reminds readers that they are never truly alone.",
                "Syahid Muhammad is an Indonesian writer known for his motivational and emotional works. His writing often focuses on self-healing, mental health, and personal growth, connecting deeply with young readers."
        ));

        nonFictionList.add(new Book(
                R.drawable.atomic_habits,
                R.drawable.atomic_habits_details,
                "Atomic Habits",
                "James Clear",
                "Rp 315.000",
                "Non-Fiction",
                "This book explains how small habits can lead to remarkable results over time. It provides practical strategies to build good habits and break bad ones. By focusing on systems instead of goals, it helps create lasting change. The book emphasizes consistency and gradual improvement.",
                "James Clear is an author and speaker focused on habits, decision making, and continuous improvement. His work combines scientific research with practical advice, helping readers achieve long-term success in life."
        ));

        nonFictionList.add(new Book(
                R.drawable.deep_work,
                R.drawable.deep_work_details,
                "Deep Work",
                "Cal Newport",
                "Rp 220.000",
                "Non-Fiction",
                "This book highlights the importance of focused, distraction-free work in a world full of interruptions. It explains how deep work leads to higher productivity and better results. The author provides strategies to improve concentration and minimize distractions. It encourages developing habits that support meaningful work.",
                "Cal Newport is a computer science professor and author known for his work on productivity and focus. His books emphasize the value of meaningful work and offer practical strategies for improving performance in work."
        ));

        nonFictionList.add(new Book(
                R.drawable.how_to_respect_myself,
                R.drawable.how_to_respect_myself_details,
                "How To Respect Myself",
                "Yoon Hong Gyun",
                "Rp 198.000",
                "Non-Fiction",
                "This book explores the importance of self-respect and emotional boundaries. It helps readers understand their feelings and build a healthier relationship with themselves. Through practical advice, it encourages confidence and self-acceptance. The book guides readers toward a more balanced and fulfilling life.",
                "Yoon Hong Gyun is a South Korean psychiatrist and author specializing in mental health and self-esteem. His writing focuses on emotional well-being, helping readers  build healthier relationships with others and themselves."
        ));

        // ADAPTER
        BookAdapter adapter = new BookAdapter(this, fictionList);

        recyclerBooks.setAdapter(adapter);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {

                if(tab.getPosition() == 0) {

                    // FICTION
                    recyclerBooks.setAdapter(
                            new BookAdapter(BooksActivity.this, fictionList)
                    );

                } else {

                    // NON-FICTION
                    recyclerBooks.setAdapter(
                            new BookAdapter(BooksActivity.this, nonFictionList)
                    );
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }
}
