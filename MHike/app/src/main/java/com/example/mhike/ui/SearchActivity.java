package com.example.mhike.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhike.R;
import com.example.mhike.adapter.HikeAdapter;
import com.example.mhike.db.DBHelper;
import com.example.mhike.model.Hike;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity
        implements HikeAdapter.OnHikeClickListener {

    private EditText etQuery;
    private RecyclerView rvResults;

    private DBHelper dbHelper;
    private HikeAdapter adapter;
    private List<Hike> allHikes = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etQuery = findViewById(R.id.etQuery);
        rvResults = findViewById(R.id.rvResults);

        dbHelper = new DBHelper(this);
        allHikes = dbHelper.getAllHikes();

        // Lúc đầu cho list rỗng, user gõ thì mới filter
        adapter = new HikeAdapter(new ArrayList<>(), this);
        rvResults.setLayoutManager(new LinearLayoutManager(this));
        rvResults.setAdapter(adapter);

        // Gõ tới đâu search tới đó
        etQuery.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                filterHikes(s.toString());
            }
        });
    }

    private void filterHikes(String query) {
        if (query == null || query.trim().isEmpty()) {
            adapter.updateData(new ArrayList<>());
            return;
        }

        String lower = query.toLowerCase();
        List<Hike> result = new ArrayList<>();
        for (Hike h : allHikes) {
            if (h.getName().toLowerCase().contains(lower)
                    || h.getLocation().toLowerCase().contains(lower)) {
                result.add(h);
            }
        }
        adapter.updateData(result);
    }
    @Override
    public void onHikeClick(Hike hike) {
        Intent intent = new Intent(this, AddEditHikeActivity.class);
        intent.putExtra("HIKE_ID", hike.getId());
        startActivity(intent);
    }


    @Override
    public void onHikeLongClick(Hike hike) {

    }
}
