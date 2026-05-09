package com.universl.railwayapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.DatePickerDialog;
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
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.navigation.NavigationView;
import com.universl.railwayapp.util.AdsMobsUtils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

public class SearchStation extends AppCompatActivity implements AdapterView.OnItemSelectedListener, NavigationView.OnNavigationItemSelectedListener {
    Spinner mSpinnerFromStation;
    TextView search, select_date;
    ImageView home;
    String selectedItem;
    NavigationView navigationView;
    DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.serach_station);
        Toolbar toolbar = findViewById(R.id.search_bar);
        navigationView = findViewById(R.id.nav_view);
        drawerLayout = findViewById(R.id.select_train_lines_root);
        setSupportActionBar(toolbar);
        //Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF'>මුල් පිටුව</font>"));
        Objects.requireNonNull(getSupportActionBar()).setTitle(Html.fromHtml("<font color='#FFFFFF' size='10'>" + "&nbsp;&nbsp;දුම්රිය කාලසටහන" + "</font>"));

        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,drawerLayout,toolbar,R.string.navigation_drawer_open,R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        home = findViewById(R.id.home);

        mSpinnerFromStation = findViewById(R.id.select_stations_spinner_from_station);
        ArrayAdapter adapter = ArrayAdapter.createFromResource(
                this,
                R.array.item1,
                R.layout.spinner
        );
        adapter.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerFromStation.setAdapter(adapter);

        search = findViewById(R.id.search);
        select_date = findViewById(R.id.select_date);

        mSpinnerFromStation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem = (String) mSpinnerFromStation.getSelectedItem();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String dateString = (String) select_date.getText();
                    LocalDate date = LocalDate.parse(dateString, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    // Get the day of the week from the LocalDate object.
                    DayOfWeek dayOfWeek = date.getDayOfWeek();

                    String day = dayOfWeek.toString();

                    char firstLetter = day.charAt(0);
                    String restOfString = day.substring(1).toLowerCase();
                    day = firstLetter + restOfString;

                    Intent intent = new Intent(SearchStation.this, SearchResultByStation.class);
                    intent.putExtra("Station", selectedItem);
                    intent.putExtra("Day", day);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(SearchStation.this, "Please select a date.", Toast.LENGTH_LONG).show();
                }

            }
        });

        select_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog();
            }
        });

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        loadAds();

    }

    public void loadAds(){
        //AdsMobsUtils.getInstance(this).loadAds(AdsMobsUtils.AsdType.NATIVE, findViewById(R.id.my_template01));
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.main){
            Intent intent = new Intent(SearchStation.this, SearchTrains.class);
            startActivity(intent);
            finish();
        }
        else if (id == R.id.station) {
            Intent intent = new Intent(SearchStation.this, SearchStation.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.tickets) {
            Intent intent = new Intent(SearchStation.this, ActivityTicket.class);
            startActivity(intent);
            finish();
        } else if (id == R.id.ticketsS) {
            Intent intent = new Intent(SearchStation.this, ActivityTicketReserved.class);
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

    public void openDialog() {
        DatePickerDialog.OnDateSetListener onDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                // Set the selected date in the text view.
                select_date.setText(String.format(Locale.getDefault(),"%02d/%02d/%04d", dayOfMonth, month + 1, year));
            }
        };
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, onDateSetListener, year, month, day);
        datePickerDialog.show();
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}