package com.example.quranpashto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    private PrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        prefManager = new PrefManager(this);

        // Read from last page
        findViewById(R.id.btnReadLast).setOnClickListener(v -> {
            Intent intent = new Intent(this, ReaderActivity.class);
            intent.putExtra("startFrom", "last");
            startActivity(intent);
        });

        // Read from start
        findViewById(R.id.btnReadStart).setOnClickListener(v -> {
            Intent intent = new Intent(this, ReaderActivity.class);
            intent.putExtra("startFrom", "start");
            startActivity(intent);
        });

        // Surah list
        findViewById(R.id.btnSurahs).setOnClickListener(v ->
                startActivity(new Intent(this, SurahListActivity.class))
        );

        // Parah list
        findViewById(R.id.btnParahs).setOnClickListener(v ->
                startActivity(new Intent(this, ParahListActivity.class))
        );

        // Bookmarks
        findViewById(R.id.btnBookmarks).setOnClickListener(v ->
                startActivity(new Intent(this, BookmarkActivity.class))
        );
    }
}
