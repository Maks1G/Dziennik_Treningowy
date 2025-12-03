package com.example.dzienniktreningowy;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class TrainingDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "training.db";
    private static final int DATABASE_VERSION = 2;

    public static final String TABLE_NAME = "trainings";
    public static final String COL_ID = "_id";
    public static final String COL_NAME = "name";
    public static final String COL_DATE = "date";
    public static final String COL_DIFFICULTY = "difficulty";
    public static final String COL_DURATION = "duration";

    public TrainingDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                COL_DATE + " TEXT, " +
                COL_DIFFICULTY + " TEXT, " +
                COL_DURATION + " INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_NAME +
                    " ADD COLUMN " + COL_DURATION + " INTEGER DEFAULT 0");
        }
    }
}
