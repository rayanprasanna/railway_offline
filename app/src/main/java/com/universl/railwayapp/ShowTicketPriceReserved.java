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

public class ShowTicketPriceReserved extends AppCompatActivity {
    String From, To, Type, Reserve;
    MyDatabaseHelper6 myDB;
    //TextView load;
    ImageView home;
    FloatingActionButton back;
    int id;
    String from, to, class1afc, class1berth, class2, class3, type, reserve;
    TextView Comes, Goes, Class1afc, Class1berth, Class2, Class3, Types, Reserved;
    TextView from1, from2 ,from3, from4, to1, to2, to3, to4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.show_ticket_prices_reserved);
        Toolbar toolbar = findViewById(R.id.search_bar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;වෙන්කරගත් ටිකට්පත්" + "</font>"));

        home = findViewById(R.id.home);
        back = findViewById(R.id.add_button);
        //load = findViewById(R.id.load);
        Comes = findViewById(R.id.station1);
        Goes = findViewById(R.id.station2);
        Types = findViewById(R.id.station3);
        Reserved = findViewById(R.id.station4);
        Class3 = findViewById(R.id.station5);
        Class2 = findViewById(R.id.station6);
        Class1afc = findViewById(R.id.station7);
        Class1berth = findViewById(R.id.station8);
        from1 = findViewById(R.id.from1);
        from2 = findViewById(R.id.from2);
        from3 = findViewById(R.id.from3);
        from4 = findViewById(R.id.from4);
        to1 = findViewById(R.id.to1);
        to2 = findViewById(R.id.to2);
        to3 = findViewById(R.id.to3);
        to4 = findViewById(R.id.to4);
        Intent intent = getIntent();

        From = intent.getStringExtra("From");
        To = intent.getStringExtra("To");
        Type = intent.getStringExtra("Type");
        Reserve = intent.getStringExtra("Reserve");

        myDB = new MyDatabaseHelper6(ShowTicketPriceReserved.this);
        File database = getApplicationContext().getDatabasePath(MyDatabaseHelper6.DATABASE_NAME);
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
                Intent intent = new Intent(ShowTicketPriceReserved.this, SearchTrains.class);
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
            InputStream is = context.getAssets().open(MyDatabaseHelper6.DATABASE_NAME);
            String databasePath = MyDatabaseHelper6.DATABASE_PATH + MyDatabaseHelper6.DATABASE_NAME;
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
        Cursor cursor = myDB.readAllData(From,To,Type,Reserve);
        try {
            if (cursor.getCount() == 0) {
                Cursor cursor1 = myDB.readAllData1(From,To,Type,Reserve);
                try {
                    if (cursor1.getCount() == 0) {
                        Toast.makeText(this, "No data.", Toast.LENGTH_SHORT).show();
                    } else {
                        while (cursor1.moveToNext()) {
                            id = Integer.parseInt(cursor1.getString(0));
                            to = cursor1.getString(1);
                            from = cursor1.getString(2);
                            class1afc = cursor1.getString(3);
                            class1berth = cursor1.getString(4);
                            class2 = cursor1.getString(5);
                            class3 = cursor1.getString(6);
                            type = cursor1.getString(7);
                            reserve = cursor1.getString(8);
                        }
                        cursor1.close();
                    }
                }catch (Exception e){
                    System.out.println(e);
                }
            } else {
                while (cursor.moveToNext()) {
                    id = Integer.parseInt(cursor.getString(0));
                    from = cursor.getString(1);
                    to = cursor.getString(2);
                    class1afc = cursor.getString(3);
                    class1berth = cursor.getString(4);
                    class2 = cursor.getString(5);
                    class3 = cursor.getString(6);
                    type = cursor.getString(7);
                    reserve = cursor.getString(8);
                }
                cursor.close();
                myDB.closeDatabase();
            }
        }catch (Exception e){
            Toast.makeText(this, String.valueOf(e), Toast.LENGTH_SHORT).show();
        }
        Comes.setText(from);
        from1.setText(from);
        from2.setText(from);
        from3.setText(from);
        from4.setText(from);
        Goes.setText(to);
        to1.setText(to);
        to2.setText(to);
        to3.setText(to);
        to4.setText(to);
        Class1afc.setText(class1afc);
        Class1berth.setText(class1berth);
        Class2.setText(class2);
        Class3.setText(class3);
        Types.setText(type);
        Reserved.setText(reserve);
    }

}