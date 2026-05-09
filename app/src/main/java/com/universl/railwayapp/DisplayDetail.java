package com.universl.railwayapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.universl.railwayapp.R;

public class DisplayDetail extends AppCompatActivity implements SelectListner{
    String Station, To, Day, Station_n, To_n;
    int ids;
    String name, from, to, arrive, leave, monday, tuesday, wednesday, thursday, friday, saturday, sunday, num, classes;
    //String url1 = "https://bizandtechceo.com/public/api/stationS";
    //String url2 = "https://bizandtechceo.com/public/api/stationS1";
    /*String url3 = "https://bizandtechceo.com/public/api/station2";
    String url4 = "https://bizandtechceo.com/public/api/station3";
    String url5 = "https://bizandtechceo.com/public/api/stationN";
    String url6 = "https://bizandtechceo.com/public/api/stationN1";
    String url7 = "https://bizandtechceo.com/public/api/stationN2";
    String url8 = "https://bizandtechceo.com/public/api/stationN3";*/
    RecyclerView recyclerView;
    TextView load;
    ImageView home;
    FloatingActionButton back;
    List<Station> items = new ArrayList<Station>();
    MyDatabaseHelper2 myDB;
    private AdView adView;
    int i = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.custom_train_shedule);
        Toolbar toolbar = findViewById(R.id.search_bar);
        setSupportActionBar(toolbar);
        //Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF'>මුල් පිටුව</font>"));
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;දුම්රිය කාලසටහන" + "</font>"));

        home = findViewById(R.id.home);
        back = findViewById(R.id.add_button);
        load = findViewById(R.id.load);
        Intent intent = getIntent();

        Station = intent.getStringExtra("Station");
        //Station_n = Station;
        To = intent.getStringExtra("To");
        //To_n = To;
        Day = intent.getStringExtra("Day");

        /*if (Station.contains(" ")) {
            Station = Station.replace(" ", "%20");
        }
        if (To.contains(" ")) {
            To = To.replace(" ", "%20");
        }
        url1 += "/" + Station + "/" + To + "/" + Day;
        url2 += "/" + Station + "/" + To + "/" + Day;*/
        /*url3 += "/" + Station + "/" + To + "/" + Day;
        url4 += "/" + Station + "/" + To + "/" + Day;
        url5 += "/" + Station + "/" + To + "/" + Day;
        url6 += "/" + Station + "/" + To + "/" + Day;
        url7 += "/" + Station + "/" + To + "/" + Day;
        url8 += "/" + Station + "/" + To + "/" + Day;*/

        myDB = new MyDatabaseHelper2(DisplayDetail.this);
        File database = getApplicationContext().getDatabasePath(MyDatabaseHelper2.DATABASE_NAME);
        if(!database.exists()){
            myDB.getReadableDatabase();
            if(copyDBFromResource(this)){
                System.out.println("Copy database succes");
            }else{
                Toast.makeText(this, "Copy data error", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        //jsonParse(url1);
        displayData();
        displayData1();

        recyclerView = findViewById(R.id.recyclerview);
        load.setVisibility(View.GONE);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new MyAdapter(getApplicationContext(),items,this));
        loadAds();

    }

    private boolean copyDBFromResource(Context context){
        try{
            InputStream is = context.getAssets().open(MyDatabaseHelper2.DATABASE_NAME);
            String databasePath = MyDatabaseHelper2.DATABASE_PATH + MyDatabaseHelper2.DATABASE_NAME;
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
        try {
            Cursor cursor = myDB.readAllData(Station, To, Day);
            if (cursor.getCount() == 0) {
                //Toast.makeText(this,"No data.", Toast.LENGTH_SHORT).show();
            } else {
                while (cursor.moveToNext()) {
                    ids = Integer.parseInt(cursor.getString(0));
                    name = cursor.getString(1);
                    from = cursor.getString(2);
                    to = cursor.getString(3);
                    arrive = cursor.getString(4);
                    leave = cursor.getString(5);
                    monday = cursor.getString(6);
                    tuesday = cursor.getString(7);
                    wednesday = cursor.getString(8);
                    thursday = cursor.getString(9);
                    friday = cursor.getString(10);
                    saturday = cursor.getString(11);
                    sunday = cursor.getString(12);
                    num = cursor.getString(13);
                    classes = cursor.getString(14);
                    String daily = null;
                    if (Objects.equals(monday, "Yes") && Objects.equals(tuesday, "Yes") && Objects.equals(wednesday, "Yes") && Objects.equals(thursday, "Yes") && Objects.equals(friday, "Yes") && Objects.equals(saturday, "Yes") && Objects.equals(sunday, "Yes")) {
                        daily = "Daily";
                    } else if (Objects.equals(monday, "Yes") && Objects.equals(tuesday, "Yes") && Objects.equals(wednesday, "Yes") && Objects.equals(thursday, "Yes") && Objects.equals(friday, "Yes")) {
                        daily = "Weekdays only";
                    } else if (Objects.equals(monday, "Yes") && Objects.equals(tuesday, "Yes") && Objects.equals(wednesday, "Yes") && Objects.equals(thursday, "Yes") && Objects.equals(friday, "Yes") && Objects.equals(saturday, "Yes")) {
                        daily = "Weekdays and Saturdays";
                    } else if (Objects.equals(saturday, "Yes") && Objects.equals(sunday, "Yes")) {
                        daily = "Weekends only";
                    } else if (Objects.equals(sunday, "Yes")) {
                        daily = "Sundays only";
                    }

                    String firstLetter = Day.substring(0, 1).toUpperCase();
                    String remaining = Day.substring(1);
                    String newDay = firstLetter + remaining;

                    items.add(new Station(name, from, to, arrive, leave, newDay, daily, classes, num));
                }
                cursor.close();
                myDB.closeDatabase();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    void displayData1(){
        Cursor cursor = myDB.readAllData1(Station,To,Day);
        if(cursor.getCount() == 0){
            if(items.isEmpty()){
                Toast.makeText(this,"No data.", Toast.LENGTH_SHORT).show();
                items.add(new Station(Station,"*No trains available*.",To,"---","---",Day,"---","---","---"));
            }
        }else{
            while(cursor.moveToNext()){
                ids = Integer.parseInt(cursor.getString(0));
                name = cursor.getString(1);
                from = cursor.getString(2);
                to = cursor.getString(3);
                monday = cursor.getString(6);
                tuesday = cursor.getString(7);
                wednesday = cursor.getString(8);
                thursday = cursor.getString(9);
                friday = cursor.getString(10);
                saturday = cursor.getString(11);
                sunday = cursor.getString(12);
                num = cursor.getString(13);
                classes = cursor.getString(14);
                String daily = null;
                if(Objects.equals(monday, "Yes") && Objects.equals(tuesday, "Yes") && Objects.equals(wednesday, "Yes") && Objects.equals(thursday, "Yes") && Objects.equals(friday, "Yes") && Objects.equals(saturday, "Yes") && Objects.equals(sunday, "Yes")){
                    daily = "Daily";
                } else if (Objects.equals(monday, "Yes") && Objects.equals(tuesday, "Yes") && Objects.equals(wednesday, "Yes") && Objects.equals(thursday, "Yes") && Objects.equals(friday, "Yes")) {
                    daily = "Weekdays only";
                } else if (Objects.equals(monday, "Yes") && Objects.equals(tuesday, "Yes") && Objects.equals(wednesday, "Yes") && Objects.equals(thursday, "Yes") && Objects.equals(friday, "Yes") && Objects.equals(saturday, "Yes")) {
                    daily = "Weekdays and Saturdays";
                } else if (Objects.equals(saturday, "Yes") && Objects.equals(sunday, "Yes")) {
                    daily = "Weekends only";
                } else if (Objects.equals(sunday, "Yes")) {
                    daily = "Sundays only";
                }

                String firstLetter = Day.substring(0, 1).toUpperCase();
                String remaining = Day.substring(1);
                String newDay = firstLetter + remaining;

                items.add(new Station(name,from,to,"---","---",newDay,daily,classes,num));
            }
            cursor.close();
            myDB.closeDatabase();
        }
    }

    public void loadAds(){
        /*adView = this.findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);*/
    }

    public void jsonParse(String url){
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        fetchAPI(response);
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                System.out.println(error);
            }
        });

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                60000, // 10 seconds timeout
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        queue.add(stringRequest);
    }

    public void jsonParseN(String url){
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        fetchAPIN(response);
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                System.out.println(error);
            }
        });

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                60000, // 10 seconds timeout
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        queue.add(stringRequest);
    }

    public void fetchAPI(String response){
        char[] chars = response.toCharArray();
        chars[0] = ' ';
        chars[chars.length - 1] = ' ';
        String output = new String(chars);
        i++;
        try {
            JSONArray jsonArray = new JSONArray(output);
            for (int i = 0; i < jsonArray.length(); i++) {
                // Parse the JSON array string into a JSONArray
                // Get the first object from the JSONArray
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                // Now, jsonObject contains the data as a JSON object
                String station = jsonObject.getString("name");
                String starts = jsonObject.getString("start");
                String ends = jsonObject.getString("end");
                String arrives = jsonObject.getString("arrive");
                String leaves = jsonObject.getString("leave");
                String monday = jsonObject.getString("Monday");
                String tuesday = jsonObject.getString("Tuesday");
                String wednesday = jsonObject.getString("Wednesday");
                String thursday = jsonObject.getString("Thursday");
                String friday = jsonObject.getString("Friday");
                String saturday = jsonObject.getString("Saturday");
                String sunday = jsonObject.getString("Sunday");
                String classes = jsonObject.getString("class");
                String id = jsonObject.getString("id");
                String daily = "";
                if(monday.equals("Yes") && tuesday.equals("Yes") && wednesday.equals("Yes") && thursday.equals("Yes") && friday.equals("Yes") && saturday.equals("Yes") && sunday.equals("Yes")){
                    daily = "Daily";
                }else if(monday.equals("Yes") && tuesday.equals("Yes") && wednesday.equals("Yes") && thursday.equals("Yes") && friday.equals("Yes") && saturday.equals("Yes")){
                    daily = "Weekdays and Saturdays";
                }else if(monday.equals("Yes") && tuesday.equals("Yes") && wednesday.equals("Yes") && thursday.equals("Yes") && friday.equals("Yes")){
                    daily = "Weekdays";
                }else if(saturday.equals("Yes") && sunday.equals("Yes")) {
                    daily = "Weekends";
                }else if(saturday.equals("Yes")) {
                    daily = "Saturdays only";
                }else if(sunday.equals("Yes")) {
                    daily = "Sundays only";
                }
                items.add(new Station(station,starts,ends,arrives,leaves,Day,daily,id,classes));
            }
        } catch (JSONException e) {
            System.out.println(e);
        }

        //jsonParseN(url2);

        /*if(i == 1){
            jsonParse(url2);
        }else if(i == 2){
            jsonParse(url3);
        }else if(i == 3){
            jsonParse(url4);
        }else if(i == 4){
            jsonParseN(url5);
        }*/

        /*if(items.isEmpty()){
            if(i == 1){
                jsonParseN(url2);
            }
            else if(i == 2){
                jsonParse(url3);
            }else if(i == 3){
                jsonParse(url4);
            }
            else{
                load.setVisibility(View.GONE);
                items.add(new Station(Station_n,"*No trains available*.",To_n,"---","---",Day));
            }
        }else{
            load.setVisibility(View.GONE);
        }*/

    }

    public void fetchAPIN(String response){
        //System.out.println(response);
        char[] chars = response.toCharArray();
        chars[0] = ' ';
        chars[chars.length - 1] = ' ';
        String output = new String(chars);
        i++;
        try {
            JSONArray jsonArray = new JSONArray(output);
            for (int i = 0; i < jsonArray.length(); i++) {
                // Parse the JSON array string into a JSONArray
                // Get the first object from the JSONArray
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                // Now, jsonObject contains the data as a JSON object
                String starts = jsonObject.getString("start");
                String ends = jsonObject.getString("end");
                String monday = jsonObject.getString("Monday");
                String tuesday = jsonObject.getString("Tuesday");
                String wednesday = jsonObject.getString("Wednesday");
                String thursday = jsonObject.getString("Thursday");
                String friday = jsonObject.getString("Friday");
                String saturday = jsonObject.getString("Saturday");
                String sunday = jsonObject.getString("Sunday");
                String classes = jsonObject.getString("class");
                String id = jsonObject.getString("id");
                String daily = "";
                if(monday.equals("Yes") && tuesday.equals("Yes") && wednesday.equals("Yes") && thursday.equals("Yes") && friday.equals("Yes") && saturday.equals("Yes") && sunday.equals("Yes")){
                    daily = "Daily";
                }else if(monday.equals("Yes") && tuesday.equals("Yes") && wednesday.equals("Yes") && thursday.equals("Yes") && friday.equals("Yes") && saturday.equals("Yes")){
                    daily = "Weekdays and Saturday";
                }else if(monday.equals("Yes") && tuesday.equals("Yes") && wednesday.equals("Yes") && thursday.equals("Yes") && friday.equals("Yes")){
                    daily = "Weekdays";
                }else if(saturday.equals("Yes") && sunday.equals("Yes")) {
                    daily = "Weekends";
                }else if(saturday.equals("Yes")) {
                    daily = "Saturdays only";
                }else if(sunday.equals("Yes")) {
                    daily = "Sundays only";
                }
                items.add(new Station(Station_n,starts,ends,"---","---",Day,daily,id,classes));
            }
        } catch (JSONException e) {
            System.out.println(e);
        }

        if(items.isEmpty()){
            items.add(new Station(Station_n,"*No trains available*.",To_n,"---","---",Day,"---","---","---"));
        }

        /*if(i == 5){
            jsonParseN(url6);
        }else if(i == 6){
            jsonParseN(url7);
        }else if(i == 7){
            jsonParseN(url8);
        }else{
            if(items.isEmpty()){
                items.add(new Station(Station_n,"*No trains available*.",To_n,"---","---",Day,"---","---","---"));
            }
        }*/

        /*if(items.isEmpty()){
            if(i == 1){
                jsonParseN(url2);
            }
            /*else if(i == 2){
                jsonParse(url3);
            }else if(i == 3){
                jsonParse(url4);
            }
            else{
                load.setVisibility(View.GONE);
                items.add(new Station(Station_n,"*No trains available*.",To_n,"---","---",Day,"---","---","---"));
            }
        }else{
            load.setVisibility(View.GONE);
        }*/

        load.setVisibility(View.GONE);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new MyAdapter(getApplicationContext(),items,this));
    }

    @Override
    public void onItemClicked(Station station) {
        String id = station.getNum();
        String daily = station.getDaily();
        String classes = station.getClasses();
        Intent intent = new Intent(DisplayDetail.this,ShowTrain.class);
        intent.putExtra("id",id);
        intent.putExtra("daily",daily);
        intent.putExtra("classes",classes);
        startActivity(intent);
    }
}
