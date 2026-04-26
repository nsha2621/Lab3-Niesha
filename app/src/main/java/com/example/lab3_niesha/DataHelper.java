package com.example.lab3_niesha;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DataHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "personalbiodata.db";
    private static final int DATABASE_VERSION = 2; // increase version when updating

    public DataHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE biodata (" +
                "no INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "dob TEXT, " +
                "gender TEXT, " +
                "address TEXT)";

        Log.d("DataHelper", "Creating table: " + CREATE_TABLE);
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d("DataHelper", "Upgrading database from " + oldVersion + " to " + newVersion);

        db.execSQL("DROP TABLE IF EXISTS biodata");
        onCreate(db);
    }
}
