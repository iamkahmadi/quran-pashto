package com.example.quranpashto;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookmarkAdapter extends RecyclerView.Adapter<BookmarkAdapter.BookmarkViewHolder> {

    private Context context;
    private List<Page> bookmarks;
    private OnBookmarkClickListener listener;

    public interface OnBookmarkClickListener {
        void onClick(int pageNumber);
        void onDelete(int pageNumber);
    }

    public BookmarkAdapter(Context context, List<Page> bookmarks, OnBookmarkClickListener listener) {
        this.context = context;
        this.bookmarks = bookmarks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookmarkViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_bookmark, parent, false);
        return new BookmarkViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookmarkViewHolder holder, int position) {
        Page page = bookmarks.get(position);
        holder.tvPage.setText("پاڼه " + page.getPageNumber()); // Pashto page text

        holder.tvPage.setOnClickListener(v -> listener.onClick(page.getPageNumber()));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(page.getPageNumber()));
    }

    @Override
    public int getItemCount() {
        return bookmarks.size();
    }

    public void updateList(List<Page> newList) {
        this.bookmarks = newList;
        notifyDataSetChanged();
    }

    static class BookmarkViewHolder extends RecyclerView.ViewHolder {
        TextView tvPage;
        ImageButton btnDelete;

        BookmarkViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPage = itemView.findViewById(R.id.tvBookmarkPage);
            btnDelete = itemView.findViewById(R.id.btnDeleteBookmark);
        }
    }
}
