package com.example.moviedbblob1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Search extends AppCompatActivity {

    SQLiteDatabase db;
    HelperDB hlp;
    EditText etyear;
    String styear1;
    ArrayList<Movie> alMovies;
    ArrayList<String> info;
    ArrayAdapter<String> adapter;
    ListView lvsMovies;
    Button btnlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etyear = findViewById(R.id.etyear1);

        lvsMovies = findViewById(R.id.lvsMovies);
        btnlist = findViewById(R.id.btnlist);

        btnlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                styear1 = etyear.getText().toString();

                alMovies=new ArrayList<>();
                info=new ArrayList<>();
                hlp=new HelperDB(getApplicationContext());
                db=hlp.getReadableDatabase();

                Cursor c = db.query(hlp.MOVES_TABLE,null,
                        hlp.MOVIE_YEAR+"=?",new String[]{styear1},
                        null,null,null);
                if (c.getCount()==0)  {
                    Toast.makeText(getApplicationContext(), "Empty table", Toast.LENGTH_SHORT).show();
                    db.close();
                    return;
                }
                c.moveToFirst();
                while (!c.isAfterLast())  {
                    String stCode = c.getString((int)c.getColumnIndex(hlp.MOVIE_CODE));
                    String stName = c.getString((int)c.getColumnIndex(hlp.MOVIE_NAME));
                    String stRate = c.getString((int)c.getColumnIndex(hlp.MOVIE_RATE));
                    String stYear = c.getString((int)c.getColumnIndex(hlp.MOVIE_YEAR));
                    String stDTime = c.getString((int)c.getColumnIndex(hlp.MOVIE_DTIME));
                    Movie movie = new Movie(stCode, stName, stRate, stYear, stDTime, null);
                    alMovies.add(movie);
                    info.add(movie.getCode()+" "+movie.getName());
                    c.moveToNext();
                }
                db.close();
                adapter = new ArrayAdapter<>(getApplicationContext(),
                        android.R.layout.simple_list_item_1,
                        info);
                lvsMovies.setAdapter(adapter);
            }
        });
    }
}