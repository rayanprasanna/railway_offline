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
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.navigation.NavigationView;

import java.util.Objects;

public class ActivityTicketReserved extends AppCompatActivity implements AdapterView.OnItemSelectedListener, NavigationView.OnNavigationItemSelectedListener{
    ImageView home;
    Spinner mSpinnerFromStation, mSpinnerToStation, train_type;
    TextView search;
    String selectedItem, selectedItem1, selectedItem2;
    String reserve = "";
    CheckBox checkBox;
    LinearLayout check;
    DrawerLayout drawerLayout;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_reserve);
        drawerLayout = findViewById(R.id.select_train_lines_root);
        navigationView = findViewById(R.id.nav_view);
        Toolbar toolbar = findViewById(R.id.search_bar);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;වෙන්කරගත් ටිකට්පත්" + "</font>"));

        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,drawerLayout,toolbar,R.string.navigation_drawer_open,R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);

        home = findViewById(R.id.homes);
        checkBox = findViewById(R.id.checkbox);
        check = findViewById(R.id.check);

        mSpinnerFromStation = findViewById(R.id.select_stations_spinner_from_station);
        ArrayAdapter adapter = ArrayAdapter.createFromResource(
                this,
                R.array.item3,
                R.layout.spinner
        );
        adapter.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerFromStation.setAdapter(adapter);

        mSpinnerToStation = findViewById(R.id.select_stations_spinner_to_station);
        ArrayAdapter adapter1 = ArrayAdapter.createFromResource(
                this,
                R.array.item3,
                R.layout.spinner
        );
        adapter1.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerToStation.setAdapter(adapter1);

        train_type = findViewById(R.id.train_type);
        ArrayAdapter adapter2 = ArrayAdapter.createFromResource(
                this,
                R.array.item2,
                R.layout.spinner
        );
        adapter2.setDropDownViewResource(R.layout.spinner_dropdown);
        train_type.setAdapter(adapter2);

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

        train_type.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem2 = (String) train_type.getSelectedItem();
                if(Objects.equals(selectedItem2, "Intercity Train")){
                    check.setVisibility(View.VISIBLE);
                }else {
                    check.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(Objects.equals(selectedItem2, "Intercity Train")){
                    if(checkBox.isChecked()){
                        reserve = "Yes";
                    }else{
                        reserve = "No";
                    }
                }else{
                    reserve = "Yes";
                }
                Intent intent = new Intent(ActivityTicketReserved.this, ShowTicketPriceReserved.class);
                intent.putExtra("From", selectedItem);
                intent.putExtra("To", selectedItem1);
                intent.putExtra("Type",selectedItem2);
                intent.putExtra("Reserve", reserve);
                startActivity(intent);
                reserve = "";
            }
        });

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityTicketReserved.this, SearchTrains.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.main){
            Intent intent = new Intent(ActivityTicketReserved.this, SearchTrains.class);
            startActivity(intent);
            finish();
        }
        else if (id == R.id.station) {
            Intent intent = new Intent(ActivityTicketReserved.this, SearchStation.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.tickets) {
            Intent intent = new Intent(ActivityTicketReserved.this, ActivityTicket.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.ticketsS) {
            Intent intent = new Intent(ActivityTicketReserved.this, ActivityTicketReserved.class);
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