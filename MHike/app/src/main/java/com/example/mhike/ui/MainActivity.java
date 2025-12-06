package com.example.mhike.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mhike.R;

public class MainActivity extends AppCompatActivity {

    private Button btnAddHike;
    private Button btnViewHikes;
    private Button btnSearchHikes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);   // layout 3 nút

        // Khớp đúng ID trong activity_main.xml
        btnAddHike = findViewById(R.id.btnAddHike);
        btnViewHikes = findViewById(R.id.btnHikeList);
        btnSearchHikes = findViewById(R.id.btnSearch);

        btnAddHike.setOnClickListener(v -> {
            startActivity(new Intent(this, AddEditHikeActivity.class));
        });

        btnViewHikes.setOnClickListener(v -> {
            startActivity(new Intent(this, HikeListActivity.class));
        });

        btnSearchHikes.setOnClickListener(v -> {
            startActivity(new Intent(this, SearchActivity.class));
        });
    }
}
