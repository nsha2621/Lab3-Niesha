package com.example.lab3_niesha;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab3_niesha.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    String[] register;
    ListView listView;
    Cursor cursor;
    DataHelper dbHelper;

    public static MainActivity ma;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ma = this;
        dbHelper = new DataHelper(this);

        listView = findViewById(R.id.listView1);

        // Open Create Biodata page
        binding.fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, CreateBiodataActivity.class);
            startActivity(intent);
        });

        RefreshList();
    }

    public void RefreshList() {

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM biodata", null);

        register = new String[cursor.getCount()];

        if (cursor.moveToFirst()) {
            for (int i = 0; i < cursor.getCount(); i++) {
                register[i] = cursor.getString(1);
                cursor.moveToNext();
            }
        }

        listView.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                register
        ));

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id) {

                final String selection = register[position];

                final CharSequence[] dialogItem = {
                        "View Biodata",
                        "Update Biodata",
                        "Delete Biodata"
                };

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Selection");

                builder.setItems(dialogItem, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {

                        switch (item) {

                            case 0:
                                Intent i = new Intent(MainActivity.this, ViewBiodataActivity.class);
                                i.putExtra("name", selection);
                                startActivity(i);
                                break;

                            case 1:
                                Intent in = new Intent(MainActivity.this, UpdateBiodataActivity.class);
                                in.putExtra("name", selection);
                                startActivity(in);
                                break;

                            case 2:
                                SQLiteDatabase db = dbHelper.getWritableDatabase();
                                db.execSQL("DELETE FROM biodata WHERE name='" + selection + "'");
                                Toast.makeText(getApplicationContext(),
                                        "Data Successfully Removed",
                                        Toast.LENGTH_SHORT).show();
                                RefreshList();
                                break;
                        }
                    }
                });

                builder.show();
            }
        });

        cursor.close();
    }
}