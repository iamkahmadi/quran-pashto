package com.example.quranpashto;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

public class ParahListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parah_list);

        RecyclerView rv = findViewById(R.id.recyclerParah);
        rv.setLayoutManager(new LinearLayoutManager(this));

        rv.setAdapter(new ParahAdapter(
                ParahIndex.getParahPages(),
                page -> {
                    Intent i = new Intent(this, ReaderActivity.class);
                    i.putExtra("startFrom", "page");
                    i.putExtra("page", page);
                    startActivity(i);
                }
        ));
    }
}
