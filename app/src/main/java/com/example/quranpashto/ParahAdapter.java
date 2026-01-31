package com.example.quranpashto;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Map;

public class ParahAdapter extends RecyclerView.Adapter<ParahAdapter.Holder> {

    public interface OnClick {
        void onClick(int page);
    }

    private Map<Integer, Integer> data;
    private OnClick listener;

    public ParahAdapter(Map<Integer, Integer> data, OnClick listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_parah, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int pos) {
        int parah = pos + 1;
        int page = data.get(parah);

        h.parah.setText("پاره " + parah + " ");
        h.page.setText("پاڼه " + page + " ");
        h.itemView.setOnClickListener(v -> listener.onClick(page));
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView parah, page;

        Holder(View v) {
            super(v);
            parah = v.findViewById(R.id.tvParah);
            page = v.findViewById(R.id.tvPage);
        }
    }
}
