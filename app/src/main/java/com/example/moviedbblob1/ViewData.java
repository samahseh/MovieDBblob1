package com.example.moviedbblob1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ViewData extends AppCompatActivity {
    ListView lvMovies;
    ArrayList<Movie> alMovies;
    ArrayList<String> info;
    ArrayAdapter<String> adapter;
    HelperDB hlp;
    SQLiteDatabase db;
    Button bAll,bBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_data);

        lvMovies=findViewById(R.id.lvMovies);
        bAll=findViewById(R.id.bAll);
        bBack =findViewById(R.id.bBack);

        bAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alMovies=new ArrayList<>();
                info=new ArrayList<>();
                hlp=new HelperDB(getApplicationContext());
                db=hlp.getReadableDatabase();
                Cursor cursor=db.query(hlp.MOVES_TABLE,
                        null, null, null,
                        null, null, null);
                if (cursor.getCount()==0)  {
                    Toast.makeText(getApplicationContext(), "Empty table", Toast.LENGTH_SHORT).show();
                    db.close();
                    return;
                }
                cursor.moveToFirst();
                while (!cursor.isAfterLast())  {
                    String stCode = cursor.getString((int)cursor.getColumnIndex(hlp.MOVIE_CODE));
                    String stName = cursor.getString((int)cursor.getColumnIndex(hlp.MOVIE_NAME));
                    String stRate = cursor.getString((int)cursor.getColumnIndex(hlp.MOVIE_RATE));
                    String stYear = cursor.getString((int)cursor.getColumnIndex(hlp.MOVIE_YEAR));
                    String stDTime = cursor.getString((int)cursor.getColumnIndex(hlp.MOVIE_DTIME));
                    byte[] imgBytes = cursor.getBlob(cursor.getColumnIndexOrThrow(hlp.MOVIE_IMAGE));

                    Movie movie = new Movie(stCode, stName, stRate,stYear,stDTime,imgBytes);
                    alMovies.add(movie);
                    info.add(movie.getCode()+" "+movie.getName());
                    cursor.moveToNext();
                }
                db.close();
                /*adapter=new ArrayAdapter<>(getApplicationContext(),
                        android.R.layout.simple_list_item_1,
                        info);
                lvMovies.setAdapter(adapter);
            */
                MoviesAdapter adapter = new MoviesAdapter(ViewData.this, alMovies);
                lvMovies.setAdapter(adapter);

            }

        });
        bBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}