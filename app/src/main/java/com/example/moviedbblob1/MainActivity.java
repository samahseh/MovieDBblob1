package com.example.moviedbblob1;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnaddm,btnlist,btnSearch,btnupdate,btndelete;
    Intent go;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnaddm = findViewById(R.id.btnaddm);
        btnlist = findViewById(R.id.btnlist);
        btnSearch =findViewById(R.id.btnSearch);
        btnupdate = findViewById(R.id.btnupdate);
        btndelete = findViewById(R.id.btndelete);
        btnaddm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                go=new Intent(getApplicationContext(), addMovies.class);
                startActivity(go);
            }
        });
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                go = new Intent(getApplicationContext(), Search.class);
                startActivity(go);
            }
        });
        btnupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                go=new Intent(getApplicationContext(), Update.class);
                startActivity(go);
            }
        });
        btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                go=new Intent(getApplicationContext(), Delete.class);
                startActivity(go);
            }
        });
        btnlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                go=new Intent(getApplicationContext(), ViewData.class);
                startActivity(go);
            }
        });
    }
}