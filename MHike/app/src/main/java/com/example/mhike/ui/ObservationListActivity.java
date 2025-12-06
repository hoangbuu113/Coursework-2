package com.example.mhike.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhike.R;
import com.example.mhike.adapter.ObservationAdapter;
import com.example.mhike.db.DBHelper;
import com.example.mhike.model.Observation;

public class ObservationListActivity extends AppCompatActivity
        implements ObservationAdapter.OnObservationClickListener {

    private RecyclerView rv;
    private Button btnAdd;
    private TextView tvHikeTitle;
    private ObservationAdapter adapter;
    private DBHelper dbHelper;

    private long hikeId = -1L;
    private String hikeName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_observation_list);

        hikeId = getIntent().getLongExtra("HIKE_ID", -1L);
        hikeName = getIntent().getStringExtra("HIKE_NAME");

        dbHelper = new DBHelper(this);

        tvHikeTitle = findViewById(R.id.tvHikeTitle);
        tvHikeTitle.setText("Observations: " + hikeName);

        rv = findViewById(R.id.rvObservations);
        btnAdd = findViewById(R.id.btnAddObservation);

        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ObservationAdapter(dbHelper.getObservations(hikeId), this);
        rv.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(ObservationListActivity.this, AddEditObservationActivity.class);
            i.putExtra("HIKE_ID", hikeId);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.updateData(dbHelper.getObservations(hikeId));
    }

    @Override
    public boolean onObservationLongClick(Observation obs) {

        new AlertDialog.Builder(this)
                .setTitle(obs.getTitle())
                .setMessage("Delete this observation?")
                .setPositiveButton("Delete", (dialogInterface, i) -> {
                    dbHelper.deleteObservation(obs.getId());
                    adapter.updateData(dbHelper.getObservations(hikeId));
                })
                .setNegativeButton("Cancel", null)
                .show();

        return true;
    }
}
