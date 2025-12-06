package com.example.mhike.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mhike.R;
import com.example.mhike.db.DBHelper;
import com.example.mhike.model.Hike;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

import java.util.Calendar;
import java.util.List;

public class AddEditHikeActivity extends AppCompatActivity {

    private EditText etName, etLocation, etDate, etLength, etDescription, etMaxHikers;
    private RadioGroup rgParking;
    private Spinner spDifficulty;
    private CheckBox cbHasViewpoint;
    private Button btnSave;

    private DBHelper dbHelper;
    private long hikeId = -1L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_hike);

        dbHelper = new DBHelper(this);

        initViews();
        setupDifficultySpinner();
        setupDatePicker();

        hikeId = getIntent().getLongExtra("HIKE_ID", -1L);
        if (hikeId != -1L) {
            loadHike();
        }

        btnSave.setOnClickListener(v -> {
            if (validateInputs()) {
                showConfirmDialog();
            }
        });
    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etLocation = findViewById(R.id.etLocation);
        etDate = findViewById(R.id.etDate);
        etLength = findViewById(R.id.etLength);
        etDescription = findViewById(R.id.etDescription);
        etMaxHikers = findViewById(R.id.etMaxHikers);
        rgParking = findViewById(R.id.rgParking);
        spDifficulty = findViewById(R.id.spDifficulty);
        cbHasViewpoint = findViewById(R.id.cbHasViewpoint);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupDifficultySpinner() {
        String[] items = {"Easy", "Moderate", "Hard"};
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDifficulty.setAdapter(adapter);
    }

    private void setupDatePicker() {
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            DatePickerDialog dlg = new DatePickerDialog(
                    AddEditHikeActivity.this,
                    (view, y, m, d) -> {
                        String text = String.format("%02d/%02d/%04d", d, m + 1, y);
                        etDate.setText(text);
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );
            dlg.show();
        });
    }

    private void loadHike() {
        List<Hike> list = dbHelper.getAllHikes();
        Hike h = null;
        for (Hike item : list) {
            if (item.getId() == hikeId) {
                h = item;
                break;
            }
        }
        if (h == null) return;

        etName.setText(h.getName());
        etLocation.setText(h.getLocation());
        etDate.setText(h.getDate());
        etLength.setText(String.valueOf(h.getLengthKm()));
        etDescription.setText(h.getDescription());
        etMaxHikers.setText(String.valueOf(h.getMaxHikers()));
        cbHasViewpoint.setChecked(h.isHasViewpoint());

        if (h.isParking()) {
            ((RadioButton) findViewById(R.id.rbParkingYes)).setChecked(true);
        } else {
            ((RadioButton) findViewById(R.id.rbParkingNo)).setChecked(true);
        }

        int diffIndex = 0;
        for (int i = 0; i < spDifficulty.getCount(); i++) {
            if (spDifficulty.getItemAtPosition(i).toString()
                    .equalsIgnoreCase(h.getDifficulty())) {
                diffIndex = i;
                break;
            }
        }
        spDifficulty.setSelection(diffIndex);
    }

    private boolean validateInputs() {
        if (TextUtils.isEmpty(etName.getText())) {
            etName.setError("Required");
            return false;
        }
        if (TextUtils.isEmpty(etLocation.getText())) {
            etLocation.setError("Required");
            return false;
        }
        if (TextUtils.isEmpty(etDate.getText())) {
            etDate.setError("Required");
            return false;
        }
        if (TextUtils.isEmpty(etLength.getText())) {
            etLength.setError("Required");
            return false;
        }
        if (rgParking.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Select parking", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private String buildSummary() {
        boolean parkingYes = rgParking.getCheckedRadioButtonId() == R.id.rbParkingYes;
        String desc = TextUtils.isEmpty(etDescription.getText())
                ? "(none)" : etDescription.getText().toString();

        String max = TextUtils.isEmpty(etMaxHikers.getText())
                ? "(not set)" : etMaxHikers.getText().toString();

        return "Name: " + etName.getText() + "\n" +
                "Location: " + etLocation.getText() + "\n" +
                "Date: " + etDate.getText() + "\n" +
                "Parking: " + (parkingYes ? "Yes" : "No") + "\n" +
                "Length: " + etLength.getText() + " km\n" +
                "Difficulty: " + spDifficulty.getSelectedItem() + "\n" +
                "Description: " + desc + "\n" +
                "Max hikers: " + max + "\n" +
                "Has viewpoint: " + (cbHasViewpoint.isChecked() ? "Yes" : "No");
    }

    /*** DIALOG CONFIRM + STYLE 2 NÚT XANH  ***/
    private void showConfirmDialog() {
        MaterialAlertDialogBuilder builder =
                new MaterialAlertDialogBuilder(this, R.style.CustomDialog)
                        .setTitle("Confirm hike")
                        .setMessage(buildSummary())
                        .setPositiveButton("Done", (dialog, which) -> saveHike())
                        .setNegativeButton("Edit", null);

        AlertDialog dialog = builder.show();

        // Lấy 2 nút ra sau khi show
        Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        Button negative = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);

        int green = getColor(R.color.colorPrimary);
        float density = getResources().getDisplayMetrics().density;
        float radius = 22f * density;
        int paddingH = (int) (20 * density);
        int paddingV = (int) (8 * density);

        if (positive != null) {
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(green);
            bg.setCornerRadius(radius);
            positive.setBackground(bg);
            positive.setTextColor(Color.WHITE);
            positive.setAllCaps(false);
            positive.setPadding(paddingH, paddingV, paddingH, paddingV);
        }

        if (negative != null) {
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(green);
            bg.setCornerRadius(radius);
            negative.setBackground(bg);
            negative.setTextColor(Color.WHITE);
            negative.setAllCaps(false);
            negative.setPadding(paddingH, paddingV, paddingH, paddingV);
        }

        // Đảm bảo dùng ColorStateList cho ripple nếu muốn (không bắt buộc)
        if (positive != null) {
            positive.setBackgroundTintList(ColorStateList.valueOf(green));
        }
        if (negative != null) {
            negative.setBackgroundTintList(ColorStateList.valueOf(green));
        }
    }

    private void saveHike() {
        boolean parkingYes = rgParking.getCheckedRadioButtonId() == R.id.rbParkingYes;
        double length = Double.parseDouble(etLength.getText().toString());
        int max = TextUtils.isEmpty(etMaxHikers.getText())
                ? 0 : Integer.parseInt(etMaxHikers.getText().toString());

        Hike h = new Hike(
                hikeId,
                etName.getText().toString(),
                etLocation.getText().toString(),
                etDate.getText().toString(),
                parkingYes,
                length,
                spDifficulty.getSelectedItem().toString(),
                etDescription.getText().toString(),
                max,
                cbHasViewpoint.isChecked()
        );

        if (hikeId == -1L) {
            dbHelper.insertHike(h);
            Toast.makeText(this, "Hike added", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.updateHike(h);
            Toast.makeText(this, "Hike updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
