package com.example.quranpashto;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {

    private static final String PREF = "quran_prefs";
    private static final String LAST_PAGE = "last_page";

    SharedPreferences prefs;

    public PrefManager(Context context) {
        prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public void saveLastPage(int page) {
        prefs.edit().putInt(LAST_PAGE, page).apply();
    }

    public int getLastPage() {
        return prefs.getInt(LAST_PAGE, 0);
    }
}
