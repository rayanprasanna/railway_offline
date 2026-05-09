package com.universl.railwayapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

public class ShowTicketPrice extends AppCompatActivity {
    String From, To;
    //TextView load;
    ImageView home;
    FloatingActionButton back;
    int id;
    MyDatabaseHelper1 myDB;
    String from, to, class1, class2, class3;
    TextView Comes, Goes, Class1, Class2, Class3;
    TextView from1, from2 ,from3, to1, to2, to3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.show_ticket_prices);
        Toolbar toolbar = findViewById(R.id.search_bar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;දුම්රිය ටිකට්පත්" + "</font>"));

        home = findViewById(R.id.home);
        back = findViewById(R.id.add_button);
        //load = findViewById(R.id.load);
        Comes = findViewById(R.id.station1);
        Goes = findViewById(R.id.station2);
        Class3 = findViewById(R.id.station3);
        Class2  = findViewById(R.id.station4);
        Class1 = findViewById(R.id.station5);
        from1 = findViewById(R.id.from1);
        from2 = findViewById(R.id.from2);
        from3 = findViewById(R.id.from3);
        to1 = findViewById(R.id.to1);
        to2 = findViewById(R.id.to2);
        to3 = findViewById(R.id.to3);
        Intent intent = getIntent();

        From = intent.getStringExtra("From");
        To = intent.getStringExtra("To");

        myDB = new MyDatabaseHelper1(ShowTicketPrice.this);
        File database = getApplicationContext().getDatabasePath(MyDatabaseHelper1.DATABASE_NAME);
        if(!database.exists()){
            myDB.getReadableDatabase();
            if(copyDBFromResource(this)){
                System.out.println("Copy database succes");
            }else{
                Toast.makeText(this, "Copy data error", Toast.LENGTH_SHORT).show();
                return;
            }
        }
        displayData();

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ShowTicketPrice.this, SearchTrains.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }

    private boolean copyDBFromResource(Context context){
        try{
            InputStream is = context.getAssets().open(MyDatabaseHelper1.DATABASE_NAME);
            String databasePath = MyDatabaseHelper1.DATABASE_PATH + MyDatabaseHelper1.DATABASE_NAME;
            OutputStream os = Files.newOutputStream(Paths.get(databasePath));
            byte[] buffer = new byte[1024];
            int length;
            while((length = is.read(buffer)) > 0){
                os.write(buffer, 0, length);
            }
            os.flush();
            os.close();
            is.close();
            return true;
        }catch(IOException e){
            e.printStackTrace();
            return false;
        }
    }

    void displayData(){
        Cursor cursor = myDB.readAllData(From,To);
        try {
            if (cursor.getCount() == 0) {
                Cursor cursor1 = myDB.readAllData1(From,To);
                try {
                    if (cursor1.getCount() == 0) {
                        Toast.makeText(this, "No data.", Toast.LENGTH_SHORT).show();
                    } else {
                        while (cursor1.moveToNext()) {
                            id = Integer.parseInt(cursor1.getString(0));
                            from = cursor1.getString(1);
                            to = cursor1.getString(2);
                            class1 = cursor1.getString(3);
                            class2 = cursor1.getString(4);
                            class3 = cursor1.getString(5);
                            //items.add(new Station(name,from,to,arrive,leave,newDay,daily,num,classes));
                        }
                        cursor1.close();
                    }
                }
                catch (Exception e){
                    System.out.println(e);
                }
            } else {
                while (cursor.moveToNext()) {
                    id = Integer.parseInt(cursor.getString(0));
                    from = cursor.getString(1);
                    to = cursor.getString(2);
                    class1 = cursor.getString(3);
                    class2 = cursor.getString(4);
                    class3 = cursor.getString(5);
                }
                cursor.close();
                myDB.closeDatabase();
            }
        }
        catch (Exception e){
            Toast.makeText(this, String.valueOf(e), Toast.LENGTH_SHORT).show();
        }

        Comes.setText(from);
        from1.setText(from);
        from2.setText(from);
        from3.setText(from);
        Goes.setText(to);
        to1.setText(to);
        to2.setText(to);
        to3.setText(to);
        Class1.setText(class1);
        Class2.setText(class2);
        Class3.setText(class3);
    }

}