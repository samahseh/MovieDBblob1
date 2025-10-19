package com.example.moviedbblob1;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class addMovies extends AppCompatActivity {

    HelperDB helperDB;
    SQLiteDatabase db;
    Context context;
    ContentValues cv;

    EditText etname, etyear, etdtime, etrate,etimage;
    Button btninsrt,btnChoosephoto,btnBack, btnTakepic;
    String stCode, stname, strate, styear, stdtime;
    int cnt=1;
    ImageView imageView;
    Bitmap selectedBitmap = null;  // נשמור כאן את התמונה שנבחרה
    private static final int GALLERY_REQUEST = 1;
    private static final int CAMERA_REQUEST = 2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_movies);

        //זה יוודא שהמשתמש (או את בשלב הפיתוח) תאשרו את הגישה לגלריה בפעם הראשונה.
        //אם לא תוסיפי את זה – גם עם הרשאות ב־Manifest זה לא יעבוד בגרסאות החדשות של Android.
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_MEDIA_IMAGES)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.READ_MEDIA_IMAGES}, 101);
        }

        etname = findViewById(R.id.etname);
        etyear = findViewById(R.id.etyear);
        etrate = findViewById(R.id.etrate);
        etdtime = findViewById(R.id.etdtime);
        btninsrt = findViewById(R.id.btninsert);
        btnChoosephoto = findViewById(R.id.btnChoosephoto);
        btnTakepic = findViewById(R.id.btnTakepic);
        btnBack = findViewById(R.id.btnBack);
        imageView = findViewById(R.id.imageView);

        context = this;
        helperDB = new HelperDB(context);

        // Check if camera is available and request permission
        if (getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.CAMERA}, 102);
            }
        } else {
            btnTakepic.setVisibility(View.GONE);
        }

//זה גורם למערכת לשאול “לאפשר גישה לתמונות?
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_MEDIA_IMAGES)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.READ_MEDIA_IMAGES}, 101);
        }

        //  בחירת תמונה מהגלריה
        btnChoosephoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent pickIntent = new Intent(Intent.ACTION_GET_CONTENT);
                pickIntent.setType("image/*");
                pickIntent.addCategory(Intent.CATEGORY_OPENABLE);
                startActivityForResult(Intent.createChooser(pickIntent, "choose photo"), GALLERY_REQUEST);


            }
        });

        btnTakepic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                    startActivityForResult(takePictureIntent, CAMERA_REQUEST);
                } else {
                    Toast.makeText(context, "No camera app found", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btninsrt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stCode = String.valueOf(++cnt);
                stname = etname.getText().toString();
                strate = etrate.getText().toString();
                styear = etyear.getText().toString();
                stdtime = etdtime.getText().toString();
                // stimage = etimage.getText().toString(); // שם התמונה שהמשתמש הקליד

                if (stname.isEmpty() || strate.isEmpty() || styear.isEmpty() || stdtime.isEmpty()) {
                    Toast.makeText(context, "please enter all details", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (selectedBitmap == null) {
                    Toast.makeText(context, "please select image", Toast.LENGTH_SHORT).show();
                    return;
                }

                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                selectedBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                byte[] imageBytes = stream.toByteArray();


                cv = new ContentValues();
                cv.put(helperDB.MOVIE_CODE, stCode);
                cv.put(helperDB.MOVIE_NAME, stname);
                cv.put(helperDB.MOVIE_RATE, strate);
                cv.put(helperDB.MOVIE_YEAR, styear);
                cv.put(helperDB.MOVIE_DTIME, stdtime);
                //cv.put(helperDB.MOVIE_IMAGE, stimage); // הוספת שם התמונה
                cv.put(helperDB.MOVIE_IMAGE, imageBytes);  // ✅ שמירה כ-BLOB


                db = helperDB.getWritableDatabase();
                db.insert(helperDB.MOVES_TABLE, null, cv);
                db.close();

                Toast.makeText(context, "OK, new Movie is added", Toast.LENGTH_LONG).show();

                // איפוס שדות
                etname.setText("");
                etrate.setText("");
                etyear.setText("");
                etdtime.setText("");
                imageView.setImageResource(android.R.drawable.ic_menu_report_image);
                selectedBitmap = null;
//the last num into table unique code
                db = helperDB.getReadableDatabase();
                Cursor c = db.rawQuery("SELECT MAX(" + helperDB.MOVIE_CODE + ") FROM " + helperDB.MOVES_TABLE, null);
                int nextCode = 1;
                if (c.moveToFirst() && !c.isNull(0)) {
                    nextCode = c.getInt(0) + 1;
                }
                c.close();
                /// ///////////////
                db.close();
                stCode = String.valueOf(nextCode);
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(go);
            }
        });

    }


    //  פעולה שמחזירה את התמונה שנבחרה מהגלריה
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == GALLERY_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri selectedImage = data.getData();
            try {
                selectedBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImage);
                imageView.setImageBitmap(selectedBitmap);
                Toast.makeText(context, "✅ התמונה נטענה בהצלחה", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "שגיאה בטעינת התמונה", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            selectedBitmap = (Bitmap) extras.get("data");
            imageView.setImageBitmap(selectedBitmap);
            Toast.makeText(context, "✅ התמונה צולמה בהצלחה", Toast.LENGTH_SHORT).show();
        }
    }
    public void insertToTable(String st1,String st2,String st3,String st4,String st5){
        cv = new ContentValues(); // ✅ חובה ליצור חדש כל פעם

        cv.put(helperDB.MOVIE_CODE,st1);
        cv.put(helperDB.MOVIE_NAME,st2);
        cv.put(helperDB.MOVIE_RATE,st3);
        cv.put(helperDB.MOVIE_YEAR,st4);
        cv.put(helperDB.MOVIE_DTIME,st5);

        db = helperDB.getWritableDatabase();
        db.insert(helperDB.MOVES_TABLE,null,cv);
        db.close();
    }

}