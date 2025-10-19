package com.example.moviedbblob1;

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

public class Delete extends AppCompatActivity {

        EditText etDeleteName;
        Button btnDelete, btnBack;
        Context context = this;
        HelperDB helperDB = new HelperDB(context);
        SQLiteDatabase db;


        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_delete);

            etDeleteName = findViewById(R.id.etDeleteName);
            btnDelete = findViewById(R.id.btnDelete);
            btnBack = findViewById(R.id.btnBack);


            // Back button → return to MainActivity
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent go = new Intent(context, MainActivity.class);
                    startActivity(go);
                }
            });

            // Delete button → remove movie by name
            btnDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String movieName = etDeleteName.getText().toString().trim();

                    if (movieName.isEmpty()) {
                        Toast.makeText(context, "Please enter a movie name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    db = helperDB.getWritableDatabase();

                    // Delete rows where movie name matches
                    int rowsDeleted = db.delete(helperDB.MOVES_TABLE,
                            helperDB.MOVIE_NAME + " = ?", new String[]{movieName});

                    db.close();

                    if (rowsDeleted > 0) {
                        Toast.makeText(context, "Movie \"" + movieName + "\" deleted successfully!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(context, "No movie found with the name \"" + movieName + "\"", Toast.LENGTH_SHORT).show();
                    }

                    etDeleteName.setText("");
                }
            });
    }
}