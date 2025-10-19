package com.example.moviedbblob1;
// MoviesAdapter.java

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MoviesAdapter extends ArrayAdapter<Movie> {

    public MoviesAdapter(Context context, ArrayList<Movie> movies) {
        super(context, 0, movies);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.row_movie, parent, false);
        }

        Movie movie = getItem(position);

        ImageView img = convertView.findViewById(R.id.imgPoster);
        TextView tv = convertView.findViewById(R.id.tvTitle);

        //tv.setText(movie.getName());
        tv.setText(movie.getName() + "\n " +
                movie.getRate() + " | " + movie.getYear());



        // כאן שלב 3 – קריאה מ-drawable לפי השם ששמרת ב-DB
        /*int resId = getContext().getResources()
                .getIdentifier(movie.getImage(), "drawable",
                        getContext().getPackageName());
        img.setImageResource(resId);
*/
        byte[] imageBytes = movie.getImage();
        if (imageBytes != null && imageBytes.length > 0) {
            Bitmap bmp = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            img.setImageBitmap(bmp);
        } else {
            img.setImageResource(android.R.drawable.ic_menu_report_image);
        }
        return convertView;
    }
}
