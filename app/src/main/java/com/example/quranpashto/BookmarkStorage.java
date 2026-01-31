package com.example.quranpashto;

import android.content.Context;

import java.util.HashSet;
import java.util.Set;

public class BookmarkStorage {

    private static final String PREF = "bookmarks";
    private static final String KEY = "bookmark_list";

    public static void save(Context c, Set<String> set) {
        c.getSharedPreferences(PREF, 0)
                .edit().putStringSet(KEY, set).apply();
    }

    public static Set<String> load(Context c) {
        return c.getSharedPreferences(PREF, 0)
                .getStringSet(KEY, new HashSet<>());
    }
}
