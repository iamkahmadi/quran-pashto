package com.example.quranpashto;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.github.chrisbanes.photoview.PhotoView;

import java.io.InputStream;
import java.util.List;

public class QuranPageAdapter extends RecyclerView.Adapter<QuranPageAdapter.PageViewHolder> {

    private Context context;
    private List<Page> pages;

    public QuranPageAdapter(Context context, List<Page> pages) {
        this.context = context;
        this.pages = pages;
    }

    @NonNull
    @Override
    public PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        PhotoView photoView = new PhotoView(context);
        photoView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        return new PageViewHolder(photoView);
    }

    @Override
    public void onBindViewHolder(@NonNull PageViewHolder holder, int position) {
        try {
            InputStream is = context.getAssets().open("pages/" + pages.get(position).getImageName());
            Bitmap bitmap = BitmapFactory.decodeStream(is);
            holder.photoView.setImageBitmap(bitmap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return pages.size();
    }

    static class PageViewHolder extends RecyclerView.ViewHolder {
        PhotoView photoView;

        PageViewHolder(@NonNull PhotoView itemView) {
            super(itemView);
            this.photoView = itemView;
        }
    }
}
