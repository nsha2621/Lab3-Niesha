package com.example.lab3_niesha;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateBiodataActivity extends AppCompatActivity {

    protected Cursor cursor;
    DataHelper dbHelper;
    Button buttonUpdate, buttonBack;
    EditText textName, textDob, textGender, textAddress;
    TextView textId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_biodata);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DataHelper(this);

        // Initialize Views
        textId = findViewById(R.id.editTextId);
        textName = findViewById(R.id.editTextName);
        textDob = findViewById(R.id.editTextDob);
        textGender = findViewById(R.id.editTextGender);
        textAddress = findViewById(R.id.editTextAddress);

        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonBack = findViewById(R.id.buttonBack);

        // Get data from intent
        String selectedName = getIntent().getStringExtra("name");

        // Retrieve data safely
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM biodata WHERE name = ?", new String[]{selectedName});

        if (cursor.moveToFirst()) {
            textId.setText(cursor.getString(0));
            textName.setText(cursor.getString(1));
            textDob.setText(cursor.getString(2));
            textGender.setText(cursor.getString(3));
            textAddress.setText(cursor.getString(4));
        }

        cursor.close();

        // Update Button
        buttonUpdate.setOnClickListener(v -> {
            SQLiteDatabase dbUpdate = dbHelper.getWritableDatabase();

            dbUpdate.execSQL("UPDATE biodata SET name=?, dob=?, gender=?, address=? WHERE id=?",
                    new Object[]{
                            textName.getText().toString(),
                            textDob.getText().toString(),
                            textGender.getText().toString(),
                            textAddress.getText().toString(),
                            textId.getText().toString()
                    });

            Toast.makeText(getApplicationContext(),
                    "Data Successfully Updated",
                    Toast.LENGTH_SHORT).show();

            MainActivity.ma.RefreshList();
            finish();
        });

        // Back Button
        buttonBack.setOnClickListener(v -> finish());
    }
}