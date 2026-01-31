package com.example.quranpashto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class BookmarkActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BookmarkAdapter adapter;
    private List<Page> bookmarkPages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmark);

        recyclerView = findViewById(R.id.recyclerViewBookmarks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadBookmarks();

        adapter = new BookmarkAdapter(this, bookmarkPages, new BookmarkAdapter.OnBookmarkClickListener() {
            @Override
            public void onClick(int pageNumber) {
                // Open ReaderActivity at selected page
                Intent intent = new Intent(BookmarkActivity.this, ReaderActivity.class);
                intent.putExtra("startFrom", "page");
                intent.putExtra("page", pageNumber);
                startActivity(intent);
            }

            @Override
            public void onDelete(int pageNumber) {
                Set<String> bookmarks = BookmarkStorage.load(BookmarkActivity.this);
                bookmarks.remove(String.valueOf(pageNumber));
                BookmarkStorage.save(BookmarkActivity.this, bookmarks);

                // Reload the list
                loadBookmarks();
                adapter.updateList(bookmarkPages);
            }
        });

        recyclerView.setAdapter(adapter);
    }

    private void loadBookmarks() {
        Set<String> set = BookmarkStorage.load(this);
        bookmarkPages = new ArrayList<>();

        // Load all pages metadata
        List<Page> allPages = AssetUtils.getPageList(this);

        for (String s : set) {
            int pageNum = Integer.parseInt(s);
            for (Page p : allPages) {
                if (p.getPageNumber() == pageNum) {
                    bookmarkPages.add(p);
                    break;
                }
            }
        }

        Collections.sort(bookmarkPages, (a, b) -> Integer.compare(a.getPageNumber(), b.getPageNumber()));
    }
}
