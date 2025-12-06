package com.example.mhike.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mhike.R;
import com.example.mhike.db.DBHelper;
import com.example.mhike.model.Observation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddEditObservationActivity extends AppCompatActivity {

    private EditText etTitle, etComments;
    private Button btnSave;
    private DBHelper dbHelper;
    private long hikeId = -1L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_observation);

        dbHelper = new DBHelper(this);
        hikeId = getIntent().getLongExtra("HIKE_ID", -1L);

        etTitle = findViewById(R.id.etObsTitle);
        etComments = findViewById(R.id.etObsComments);
        btnSave = findViewById(R.id.btnSaveObs);

        btnSave.setOnClickListener(v -> {

            // Validate title
            if (TextUtils.isEmpty(etTitle.getText())) {
                etTitle.setError("Required");
                return;
            }

            // Generate timestamp
            String time = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                    .format(new Date());

            // Create observation object
            Observation obs = new Observation(
                    0,
                    hikeId,
                    etTitle.getText().toString(),
                    time,
                    etComments.getText().toString()
            );

            // Insert into database
            dbHelper.insertObservation(obs);
            Toast.makeText(this, "Observation added", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
