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
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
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

public class ShowTrain extends AppCompatActivity {
    String id, daily, classes;
    //String url1 = "https://bizandtechceo.com/public/api/station";
    //String url2 = "https://bizandtechceo.com/public/api/station1";
    /*String url3 = "https://bizandtechceo.com/public/api/station2";
    String url4 = "https://bizandtechceo.com/public/api/station3";*/
    RecyclerView recyclerView;
    TextView load, Daily, Classes;
    ImageView home;
    FloatingActionButton back;
    List<Train> items = new ArrayList<Train>();
    MyDatabaseHelper3 myDB;
    int Id;
    int i = 0;
    String name, arrive, leave;
    private AdView adView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.show_train);
        Toolbar toolbar = findViewById(R.id.search_bar);
        setSupportActionBar(toolbar);
        //Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF'>මුල් පිටුව</font>"));
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;දුම්රිය කාලසටහන" + "</font>"));

        home = findViewById(R.id.home);
        back = findViewById(R.id.add_button);
        load = findViewById(R.id.load);
        Daily = findViewById(R.id.status1_1TextView);
        Classes = findViewById(R.id.status2_1TextView);

        Intent intent = getIntent();

        id = intent.getStringExtra("id");
        daily = intent.getStringExtra("daily");
        classes = intent.getStringExtra("classes");
        Daily.setText(daily);
        Classes.setText(classes);
        /*url1 += "/" + id;
        url2 += "/" + id;*/
        /*url3 += "/" + id;
        url4 += "/" + id;*/

        myDB = new MyDatabaseHelper3(ShowTrain.this);
        File database = getApplicationContext().getDatabasePath(MyDatabaseHelper3.DATABASE_NAME);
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
                Intent intent = new Intent(ShowTrain.this, SearchTrains.class);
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

        //jsonParse(url1);

        recyclerView = findViewById(R.id.recyclerview);
        load.setVisibility(View.GONE);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new MyAdapter1(getApplicationContext(),items));

        loadAds();

    }

    private boolean copyDBFromResource(Context context){
        try{
            InputStream is = context.getAssets().open(MyDatabaseHelper3.DATABASE_NAME);
            String databasePath = MyDatabaseHelper3.DATABASE_PATH + MyDatabaseHelper3.DATABASE_NAME;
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
        try{
            Cursor cursor = myDB.readData(id);
            if(cursor.getCount() == 0){
                Toast.makeText(this,"No data.", Toast.LENGTH_SHORT).show();
            }else{
                while(cursor.moveToNext()){
                    Id = Integer.parseInt(cursor.getString(0));
                    name = cursor.getString(2);
                    arrive = cursor.getString(3);
                    leave = cursor.getString(4);
                    items.add(new Train(name,arrive,leave));
                }
                cursor.close();
                myDB.closeDatabase();
            }
        }catch(Exception e){
            Toast.makeText(this,"No data.", Toast.LENGTH_SHORT).show();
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
                String arrives = jsonObject.getString("arrive");
                String leaves = jsonObject.getString("leave");
                items.add(new Train(station,arrives,leaves));
            }
        } catch (JSONException e) {
            System.out.println(e);
        }

        //jsonParseN(url2);

        /*if(items.isEmpty()){
            if(i == 1){
                jsonParse(url2);
            }else if(i == 2){
                jsonParse(url3);
            }else if(i == 3){
                jsonParse(url4);
            }else{
                load.setVisibility(View.GONE);
                items.add(new Train("*Sorry! Data is not available*.","---","---"));
            }
        }else{
            load.setVisibility(View.GONE);
        }*/

    }

    public void fetchAPIN(String response){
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
                String arrives = jsonObject.getString("arrive");
                String leaves = jsonObject.getString("leave");
                items.add(new Train(station,arrives,leaves));
            }
        } catch (JSONException e) {
            System.out.println(e);
        }

        /*if(items.isEmpty()){
            if(i == 1){
                jsonParse(url2);
            }else if(i == 2){
                jsonParse(url3);
            }else if(i == 3){
                jsonParse(url4);
            }else{
                load.setVisibility(View.GONE);
                items.add(new Train("*Sorry! Data is not available*.","---","---"));
            }
        }else{
            load.setVisibility(View.GONE);
        }*/

        if(items.isEmpty()){
            items.add(new Train("*Sorry! Data is not available*.","---","---"));
        }

        load.setVisibility(View.GONE);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new MyAdapter1(getApplicationContext(),items));

    }

}