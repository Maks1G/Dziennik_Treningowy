package com.example.dzienniktreningowy;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recycler;
    ArrayList<Training> list = new ArrayList<>();
    TrainingAdapter adapter;
    TrainingDbHelper helper;

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TrainingAdapter(list);
        recycler.setAdapter(adapter);

        helper = new TrainingDbHelper(this);

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> {
            startActivity(new Intent(this, AddTrainingActivity.class));
        });

        loadData();
    }

    private void loadData() {
        list.clear();
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor c = db.query(TrainingDbHelper.TABLE_NAME, null,
                null, null, null, null, TrainingDbHelper.COL_ID + " DESC");

        while (c.moveToNext()) {
            list.add(new Training(
                    c.getInt(c.getColumnIndexOrThrow(TrainingDbHelper.COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(TrainingDbHelper.COL_NAME)),
                    c.getString(c.getColumnIndexOrThrow(TrainingDbHelper.COL_DATE)),
                    c.getString(c.getColumnIndexOrThrow(TrainingDbHelper.COL_DIFFICULTY)),
                    c.getInt(c.getColumnIndexOrThrow(TrainingDbHelper.COL_DURATION))
            ));
        }

        c.close();
        adapter.notifyDataSetChanged();
    }
}
