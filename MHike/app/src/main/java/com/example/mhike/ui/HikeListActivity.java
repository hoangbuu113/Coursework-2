package com.example.mhike.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhike.R;
import com.example.mhike.adapter.HikeAdapter;
import com.example.mhike.db.DBHelper;
import com.example.mhike.model.Hike;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class HikeListActivity extends AppCompatActivity implements HikeAdapter.OnHikeClickListener {

    private RecyclerView rvHikes;
    private Button btnDeleteAll;
    private HikeAdapter adapter;
    private DBHelper dbHelper;
    private List<Hike> hikes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hike_list);

        rvHikes = findViewById(R.id.rvHikes);
        btnDeleteAll = findViewById(R.id.btnDeleteAll);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);

        dbHelper = new DBHelper(this);

        adapter = new HikeAdapter(new ArrayList<>(), this);
        rvHikes.setLayoutManager(new LinearLayoutManager(this));
        rvHikes.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(HikeListActivity.this, AddEditHikeActivity.class);
            startActivity(intent);
        });

        btnDeleteAll.setOnClickListener(v -> {
            if (hikes.isEmpty()) {
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Delete ALL hikes")
                    .setMessage("This will delete every hike and its observations. Are you sure?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        dbHelper.deleteAll();
                        loadHikes();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        loadHikes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHikes();
    }

    private void loadHikes() {
        hikes = dbHelper.getAllHikes();
        adapter.updateData(hikes);
    }

    @Override
    public void onHikeClick(Hike hike) {
        Intent intent = new Intent(HikeListActivity.this, ObservationListActivity.class);
        intent.putExtra("HIKE_ID", hike.getId());
        intent.putExtra("HIKE_NAME", hike.getName());
        startActivity(intent);
    }

    @Override
    public void onHikeLongClick(Hike hike) {
        new AlertDialog.Builder(this)
                .setTitle(hike.getName())
                .setMessage("Delete this hike and all its observations?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    dbHelper.deleteHike(hike.getId());
                    loadHikes();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
