package com.example.moviedbblob1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class HelperDB extends SQLiteOpenHelper
{
    public static final String DB_FILE = "info.db";

    public static final String MOVES_TABLE= "Movies";
    public static final String MOVIE_CODE= "mcode";
    public static final String MOVIE_NAME = "mname";
    public static final String MOVIE_RATE = "mrate";
    public static final String MOVIE_YEAR = "myear";
    public static final String MOVIE_DTIME = "mdtime";
    public static final String MOVIE_IMAGE = "mimage";


    public HelperDB(@Nullable Context context)
    {
        super(context, DB_FILE, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String st = "CREATE TABLE IF NOT EXISTS " + MOVES_TABLE;
        st += " (" +
                MOVIE_CODE + " TEXT UNIQUE, " +
                MOVIE_NAME + " TEXT, " +
                MOVIE_RATE + " TEXT, " +
                MOVIE_YEAR + " TEXT, " +
                MOVIE_DTIME + " TEXT, " +
                MOVIE_IMAGE + " BLOB);";   // ← כתובת/שם התמונה- בוצע שינוי
        db.execSQL(st);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }


}
