package com.example.quranpashto;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Map;

public class SurahAdapter extends RecyclerView.Adapter<SurahAdapter.Holder> {

    public interface OnSurahClick {
        void onClick(int page);
    }

    private Map<Integer, Integer> surahPages;
    private OnSurahClick listener;

    public SurahAdapter(Map<Integer, Integer> surahPages, OnSurahClick listener) {
        this.surahPages = surahPages;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_surah, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        int surahNo = position + 1;
        Integer page = surahPages.get(surahNo);
        if (page == null) return;

        h.name.setText(SurahNames.NAMES[position]);
        h.meta.setText("سورة " + surahNo + " • پاڼه " + page);

        h.itemView.setOnClickListener(v -> listener.onClick(page));
    }

    @Override
    public int getItemCount() {
        return surahPages.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView name, meta;

        Holder(View v) {
            super(v);
            name = v.findViewById(R.id.tvSurahName);
            meta = v.findViewById(R.id.tvSurahMeta);
        }
    }
}
