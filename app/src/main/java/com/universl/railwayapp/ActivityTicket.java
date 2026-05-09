package com.universl.railwayapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.navigation.NavigationView;
import com.universl.railwayapp.util.AdsMobsUtils;

import java.util.Objects;

public class ActivityTicket extends AppCompatActivity implements AdapterView.OnItemSelectedListener, NavigationView.OnNavigationItemSelectedListener{
    ImageView home;
    Spinner mSpinnerFromStation, mSpinnerToStation;
    TextView search;
    String selectedItem, selectedItem1;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket);
        drawerLayout = findViewById(R.id.select_train_lines_root);
        navigationView = findViewById(R.id.nav_view);
        Toolbar toolbar = findViewById(R.id.search_bar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;දුම්රිය ටිකට්පත්" + "</font>"));

        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,drawerLayout,toolbar,R.string.navigation_drawer_open,R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);

        home = findViewById(R.id.homes);

        mSpinnerFromStation = findViewById(R.id.select_stations_spinner_from_station);
        ArrayAdapter adapter = ArrayAdapter.createFromResource(
                this,
                R.array.item4,
                R.layout.spinner
        );
        adapter.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerFromStation.setAdapter(adapter);

        mSpinnerToStation = findViewById(R.id.select_stations_spinner_to_station);
        ArrayAdapter adapter1 = ArrayAdapter.createFromResource(
                this,
                R.array.item4,
                R.layout.spinner
        );
        adapter1.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerToStation.setAdapter(adapter1);

        search = findViewById(R.id.search);

        mSpinnerFromStation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem = (String) mSpinnerFromStation.getSelectedItem();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        mSpinnerToStation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem1 = (String) mSpinnerToStation.getSelectedItem();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityTicket.this, ShowTicketPrice.class);
                intent.putExtra("From", selectedItem);
                intent.putExtra("To", selectedItem1);
                startActivity(intent);
            }
        });

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityTicket.this, SearchTrains.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });

        loadAd();
    }

    public void loadAd(){
        //AdsMobsUtils.getInstance(this).loadAds(AdsMobsUtils.AsdType.NATIVE, findViewById(R.id.my_template01));
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.main){
            Intent intent = new Intent(ActivityTicket.this, SearchTrains.class);
            startActivity(intent);
            finish();
        }
        else if (id == R.id.station) {
            Intent intent = new Intent(ActivityTicket.this, SearchStation.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.tickets) {
            Intent intent = new Intent(ActivityTicket.this, ActivityTicket.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.ticketsS) {
            Intent intent = new Intent(ActivityTicket.this, ActivityTicketReserved.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.share) {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=com.universl.railwayapp");
            sendIntent.setType("text/plain");
            Intent chooserIntent = Intent.createChooser(sendIntent, "Share via");
            startActivity(chooserIntent);
        } else if (id == R.id.rate) {
            rate();
        }
        return true;
    }

    public void rate() {
        androidx.appcompat.app.AlertDialog.Builder alert = new androidx.appcompat.app.AlertDialog.Builder(this);
        alert.setIcon(R.mipmap.ic_launcher);
        alert.setTitle(R.string.app_name);
        alert.setMessage("Do you like this app?");
        alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=com.universl.railwayapp")));
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.universl.railwayapp")));
                }
            }
        });
        alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        alert.create().show();
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}