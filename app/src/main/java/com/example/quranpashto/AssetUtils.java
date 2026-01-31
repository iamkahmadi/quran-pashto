package com.example.quranpashto;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class AssetUtils {

    public static List<Page> getPageList(Context context) {
        List<Page> pages = new ArrayList<>();
        try {
            InputStream is = context.getAssets().open("metadata.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String jsonStr = new String(buffer, "UTF-8");
            JSONArray arr = new JSONArray(jsonStr);

            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                int pageNumber = obj.getInt("page");
                String image = obj.getString("image");
                pages.add(new Page(pageNumber, image));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return pages;
    }
}
