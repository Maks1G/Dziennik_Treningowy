package com.example.dzienniktreningowy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.time.LocalDate;

public class AddTrainingActivity extends AppCompatActivity {

    EditText editName, editDuration;
    Spinner spinnerDiff;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_training);

        editName = findViewById(R.id.editName);
        editDuration = findViewById(R.id.editDuration);
        spinnerDiff = findViewById(R.id.spinnerDifficulty);

        String[] diff = {"łatwy", "średni", "trudny"};
        spinnerDiff.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, diff));

        Button save = findViewById(R.id.btnSave);
        Button cancel = findViewById(R.id.btnCancel);

        save.setOnClickListener(v -> saveTraining());
        cancel.setOnClickListener(v -> finish());
    }

    private void saveTraining() {
        String name = editName.getText().toString();
        String durationStr = editDuration.getText().toString();

        if (name.isEmpty() || durationStr.isEmpty()) {
            Toast.makeText(this, "Uzupełnij wszystkie pola", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationStr);
        if (duration <= 0) {
            Toast.makeText(this, "Czas musi być większy od 0", Toast.LENGTH_SHORT).show();
            return;
        }

        String date = LocalDate.now().toString();
        String difficulty = spinnerDiff.getSelectedItem().toString();

        TrainingDbHelper helper = new TrainingDbHelper(this);
        SQLiteDatabase db = helper.getWritableDatabase();

        ContentValues v = new ContentValues();
        v.put(TrainingDbHelper.COL_NAME, name);
        v.put(TrainingDbHelper.COL_DATE, date);
        v.put(TrainingDbHelper.COL_DIFFICULTY, difficulty);
        v.put(TrainingDbHelper.COL_DURATION, duration);

        db.insert(TrainingDbHelper.TABLE_NAME, null, v);

        Toast.makeText(this, "Zapisano!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
