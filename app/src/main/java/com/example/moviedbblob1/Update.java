package com.example.moviedbblob1;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Update extends AppCompatActivity {

    EditText etOldName, etNewName, etNewRate;
    Button btnUpdate, btnBack;
    SQLiteDatabase db;
    Context context = this;
    HelperDB helperDB = new HelperDB(context);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        etOldName = findViewById(R.id.etOldName);
        etNewName = findViewById(R.id.etNewName);
        etNewRate = findViewById(R.id.etNewRate);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnBack = findViewById(R.id.btnBack);

        // כפתור חזרה
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go = new Intent(context, MainActivity.class);
                startActivity(go);
            }
        });
// כפתור עדכון
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String oldName = etOldName.getText().toString().trim();
                String newName = etNewName.getText().toString().trim();
                String newRate = etNewRate.getText().toString().trim();

                if (oldName.isEmpty()) {
                    Toast.makeText(context, "Please enter movies name", Toast.LENGTH_SHORT).show();
                    return;
                }

                db = helperDB.getWritableDatabase();
                ContentValues cv = new ContentValues();

                if (!newName.isEmpty())
                    cv.put(helperDB.MOVIE_NAME, newName);
                if (!newRate.isEmpty())
                    cv.put(helperDB.MOVIE_RATE, newRate);

                //כשאנחנו רוצים לעדכן נתונים קיימים בבסיס נתונים, אנחנו משתמשים בפעולה update().
                //היא מקבלת:
                //שם הטבלה
                //ערכים חדשים (ContentValues)
                //תנאי WHERE שמציין אילו רשומות לעדכן.
                int rows = db.update(helperDB.MOVES_TABLE, cv,
                        helperDB.MOVIE_NAME + " = ?", new String[]{oldName});

                db.close();

                if (rows > 0)
                    Toast.makeText(context, "the movies is updated successful", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(context, "the name is not found", Toast.LENGTH_SHORT).show();

                etOldName.setText("");
                etNewName.setText("");
                etNewRate.setText("");
            }
        });

    }
}