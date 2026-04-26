package com.example.lab3_niesha;

import android.os.Bundle;
import android.database.Cursor;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.database.sqlite.SQLiteDatabase;

import android.widget.TextView;
import android.widget.Button;

public class ViewBiodataActivity extends AppCompatActivity {

    protected Cursor cursor;
    DataHelper dbHelper;
    TextView textId, textName, textDob, textGender, textAddress;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_biodata);

        // ✅ KEEP ONLY UI padding here
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ✅ MOVE ALL YOUR LOGIC OUTSIDE
        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.textViewId);
        textName = findViewById(R.id.textViewName);
        textDob = findViewById(R.id.textViewDob);
        textGender = findViewById(R.id.textViewGender);
        textAddress = findViewById(R.id.textViewAddress);
        btnBack = findViewById(R.id.buttonBack);

        // Retrieve data
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery(
                "SELECT * FROM biodata WHERE name = ?",
                new String[]{getIntent().getStringExtra("name")}
        );

        if (cursor.moveToFirst()) {
            textId.setText(cursor.getString(0));
            textName.setText(cursor.getString(1));
            textDob.setText(cursor.getString(2));
            textGender.setText(cursor.getString(3));
            textAddress.setText(cursor.getString(4));
        }

        cursor.close();

        // Back button
        btnBack.setOnClickListener(v -> finish());
    }
}