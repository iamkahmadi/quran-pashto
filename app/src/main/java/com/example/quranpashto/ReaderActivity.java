package com.example.quranpashto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReaderActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TextView indicator;
    private PrefManager prefManager;
    private List<Page> pages;
    private ImageButton btnBookmark;
    private EditText etPage;
    private Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reader);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        viewPager = findViewById(R.id.viewPager);
        indicator = findViewById(R.id.pageIndicator);
        btnBookmark = findViewById(R.id.btnBookmark);
        etPage = findViewById(R.id.etPage);
        btnGo = findViewById(R.id.btnGoPage);

        prefManager = new PrefManager(this);

        // Load pages from metadata.json
        pages = AssetUtils.getPageList(this);

        // RTL for Arabic/Pashto
        viewPager.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        QuranPageAdapter adapter = new QuranPageAdapter(this, pages);
        viewPager.setAdapter(adapter);

        // Determine start page
        int startPageNumber = 1;
        String startFrom = getIntent().getStringExtra("startFrom");
        if ("last".equals(startFrom)) {
            startPageNumber = prefManager.getLastPage() + 1;
        } else if ("page".equals(startFrom)) {
            startPageNumber = getIntent().getIntExtra("page", 1);
        }

        int startIndex = findPageIndexByNumber(startPageNumber);
        viewPager.setCurrentItem(startIndex, false);

        updateIndicator(startIndex);
        updateBookmarkIcon(startIndex);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                int pageNumber = pages.get(position).getPageNumber();
                prefManager.saveLastPage(pageNumber - 1); // 0-based

                updateIndicator(position);
                updateBookmarkIcon(position);
            }
        });

        // Bookmark button click
        btnBookmark.setOnClickListener(v -> {
            int pos = viewPager.getCurrentItem();
            int pageNumber = pages.get(pos).getPageNumber();

            Set<String> bookmarks = new HashSet<>(BookmarkStorage.load(this));
            String key = String.valueOf(pageNumber);

            if (bookmarks.contains(key)) {
                bookmarks.remove(key);
                Toast.makeText(this, "نښان لرې شو", Toast.LENGTH_SHORT).show();
            } else {
                bookmarks.add(key);
                Toast.makeText(this, "پاڼه " + pageNumber + " نښه شوه", Toast.LENGTH_SHORT).show();
            }

            BookmarkStorage.save(this, bookmarks);
            updateBookmarkIcon(pos);
        });

        // Go to page button
        btnGo.setOnClickListener(v -> {
            try {
                int inputPage = Integer.parseInt(etPage.getText().toString());
                int targetIndex = findPageIndexByNumber(inputPage);
                if (targetIndex != -1) {
                    viewPager.setCurrentItem(targetIndex, true);
                } else {
                    Toast.makeText(this, "د پاڼې نمبر سم نه دی", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "مهرباني وکړئ سم نمبر ولیکئ", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateIndicator(int position) {
        int pageNumber = pages.get(position).getPageNumber();
        // Pashto page indicator
        indicator.setText("پاڼه " + pageNumber + " / " + pages.size());
    }

    private void updateBookmarkIcon(int position) {
        int pageNumber = pages.get(position).getPageNumber();
        Set<String> bookmarks = BookmarkStorage.load(this);

        if (bookmarks.contains(String.valueOf(pageNumber))) {
            btnBookmark.setColorFilter(Color.BLACK);
            btnBookmark.setContentDescription("نښان لرې کول");
        } else {
            btnBookmark.setColorFilter(Color.GRAY);
            btnBookmark.setContentDescription("نښان اضافه کول");
        }
    }

    private int findPageIndexByNumber(int pageNumber) {
        for (int i = 0; i < pages.size(); i++) {
            if (pages.get(i).getPageNumber() == pageNumber) return i;
        }
        return -1;
    }
}
