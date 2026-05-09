package com.universl.railwayapp;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.DatePickerDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.ads.AdView;
import com.google.android.material.navigation.NavigationView;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;

import com.universl.railwayapp.modal.SmsConfig;
import com.universl.railwayapp.modal.SmsGroup;
import com.universl.railwayapp.modal.SmsGroupProvider;
import com.universl.railwayapp.smsnotifier.MessageManager;
import com.universl.smsnotifier.APIPinManager;
import com.universl.smsnotifier.AppOperator;
import com.universl.smsnotifier.SMSNotifireUtils;

public class SearchTrains extends AppCompatActivity
        implements AdapterView.OnItemSelectedListener, NavigationView.OnNavigationItemSelectedListener {

    Spinner mSpinnerFromStation, mSpinnerToStation;
    TextView search, select_date;
    ImageView power;
    String selectedItem;
    String selectedItem1;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    private AdView adView;

    // -------------------------------------------------------------------------
    // USSD Code Table — index MUST match SmsGroupProvider.getRandomGroups() order
    //
    //  index | Service             | Dialog/Hutch/Airtel  | Mobitel
    //  ------|---------------------|----------------------|------------
    //    0   | Train / Trainx      | #781*121#            | #780*171#
    //    1   | Supiri / SupiriApp  | #781*570#            | #771*270#
    //    2   | My Lagnax           | #780*751#            | #780*751#
    //    3   | Supiri / SupiriApp  | #781*570#            | #771*270#
    //    4   | Vtrack              | #775*743#            | #771*743#
    //    5   | Chat On             | null (N/A)           | #780*181#
    //    6   | My Lagnax           | #780*751#            | #780*751#
    //    7   | myCooker            | #781*117#            | null (N/A)
    //    8   | Lucky Num           | #780*591#            | #771*203#
    //    9   | NKT                 | #780*942#            | #780*942#
    //   10   | KG App              | #781*256#            | #780*161#
    //   11   | Baba Pro            | #780*952#            | #780*952#
    // -------------------------------------------------------------------------
    private static final String[][] USSD_TABLE = {
            { "SMS Alerts Manager",             "#781*121#", "#780*171#" },  // 0 Train / Trainx
            { "SMS Alerts Manager",             "#781*570#", "#771*270#" },  // 1 Supiri / SupiriApp
            { "SMS Alerts Manager",             "#780*751#", "#780*751#" },  // 2 My Lagnax
            { "SMS Alerts Manager",             "#780*844#", null        },  // 3 mdate
            { "SMS Alerts Manager",             "#775*743#", "#771*743#" },  // 4 Vtrack
            { "SMS Alerts Manager",            null,         "#780*181#" }, // 5 Chat On
            { "SMS Alerts Manager",             "#781*117#", null         }, // 6 myCooker
            { "SMS Alerts Manager",             "#780*591#", "#771*203#" },  // 7 Lucky Num
            { "SMS Alerts Manager",             "#780*942#", "#780*942#" },  // 8 NKT
            //{ "SMS Alerts Manager",             "#781*256#", "#780*161#" },  // 9 KG App USSD did not work for KG App
            { "SMS Alerts Manager",             "#780*952#", "#780*952#" },  // 10 Baba Pro
            { "SMS Alerts Manager",             "#780*975#", null        },  // 11 O_Wadan
            { "SMS Alerts Manager",             "#781*122#", null        }   // 12 vadan
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_select_station);

        Toolbar toolbar = findViewById(R.id.search_bar);
        drawerLayout = findViewById(R.id.select_train_lines_root);
        navigationView = findViewById(R.id.nav_view);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setTitle(
                Html.fromHtml("<font color='#FFFFFF' size='10'>&nbsp;&nbsp;දුම්රිය කාලසටහන</font>"));

        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);

        power = findViewById(R.id.power);

        mSpinnerFromStation = findViewById(R.id.select_stations_spinner_from_station);
        ArrayAdapter adapter = ArrayAdapter.createFromResource(this, R.array.item1, R.layout.spinner);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerFromStation.setAdapter(adapter);

        mSpinnerToStation = findViewById(R.id.select_stations_spinner_to_station);
        ArrayAdapter adapter1 = ArrayAdapter.createFromResource(this, R.array.item1, R.layout.spinner);
        adapter1.setDropDownViewResource(R.layout.spinner_dropdown);
        mSpinnerToStation.setAdapter(adapter1);

        search = findViewById(R.id.search);
        select_date = findViewById(R.id.select_date);

        mSpinnerFromStation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem = (String) mSpinnerFromStation.getSelectedItem();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        mSpinnerToStation.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem1 = (String) mSpinnerToStation.getSelectedItem();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String dateString = (String) select_date.getText();
                    LocalDate date = LocalDate.parse(dateString, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    DayOfWeek dayOfWeek = date.getDayOfWeek();
                    String day = dayOfWeek.toString();
                    day = day.charAt(0) + day.substring(1).toLowerCase();

                    Intent intent = new Intent(SearchTrains.this, DisplayDetail.class);
                    intent.putExtra("Station", selectedItem);
                    intent.putExtra("To", selectedItem1);
                    intent.putExtra("Day", day);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(SearchTrains.this, "Please select a date.", Toast.LENGTH_LONG).show();
                }
            }
        });

        select_date.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { openDialog(); }
        });

        power.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) { finish(); }
        });

        try {
            smsNotify();
        } catch (Exception e) {
            Log.e("SearchTrains", "smsNotify error: " + e.getMessage());
        }

        loadAds();

        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    // -------------------------------------------------------------------------
    // USSD Notification
    // -------------------------------------------------------------------------

    /**
     * Flow:
     *  1. Pick a SmsGroup from SmsGroupProvider (default on first launch, random after).
     *  2. The group index directly maps to a row in USSD_TABLE.
     *  3. Detect the user's carrier → pick the right SmsConfig (mobitel / dialog / hutch)
     *     and the matching USSD code column.
     *  4. Build the display message from SmsConfig.text + SmsConfig.charge.
     *  5. Show APIPinManager's NO / YES dialog.
     *     - NO  → dismiss.
     *     - YES → ACTION_DIAL (no CALL_PHONE permission required).
     */
    private void smsNotify() {
        SharedPreferences prefs = getSharedPreferences("sms_pref", MODE_PRIVATE);
        boolean firstLaunch = prefs.getBoolean("first_launch", true);

        SmsGroup group;
        int tableIndex;

        if (firstLaunch) {
            group      = SmsGroupProvider.getDefaultGroup();
            tableIndex = 0;                        // Train / Trainx is always index 0
            prefs.edit().putBoolean("first_launch", false).apply();
        } else {
            List<SmsGroup> groups = SmsGroupProvider.getRandomGroups();
            tableIndex = new Random().nextInt(Math.min(groups.size(), USSD_TABLE.length));
            group      = groups.get(tableIndex);
        }

        // Detect carrier
        String sp = SMSNotifireUtils.getServiceProvider(this);
        boolean isMobitel      = com.universl.smsnotifier.Constants.SP_MOBITEL.equalsIgnoreCase(sp)
                || com.universl.smsnotifier.Constants.SP_MOBITEL1.equalsIgnoreCase(sp);
        boolean isDialog       = com.universl.smsnotifier.Constants.SP_DIALOG1.equalsIgnoreCase(sp)
                || com.universl.smsnotifier.Constants.SP_DIALOG2.equalsIgnoreCase(sp)
                || com.universl.smsnotifier.Constants.SP_DIALOG3.equalsIgnoreCase(sp);
        boolean isHutchAirtel  = com.universl.smsnotifier.Constants.SP_HUTCH.equalsIgnoreCase(sp)
                || com.universl.smsnotifier.Constants.SP_AIRTEL.equalsIgnoreCase(sp);

        String[] row       = USSD_TABLE[tableIndex];
        String serviceName = row[0];
        String dialogCode  = row[1];   // Dialog / Hutch / Airtel column
        String mobitelCode = row[2];   // Mobitel column

        // --- Build operators list (needed for Mobitel OTP flow) ---
        List<AppOperator> operators = new ArrayList<>();

        if (group.mobitel != null) {
            SmsConfig c = group.mobitel;
            operators.add(new AppOperator(c.appId, c.appPassword, null,
                    getPackageName(), c.apiType));
        }
        if (group.dialog != null) {
            SmsConfig c = group.dialog;
            operators.add(new AppOperator(c.appId, c.appPassword, null,
                    getPackageName(), c.apiType));
        }
        if (group.hutch != null) {
            SmsConfig c = group.hutch;
            operators.add(new AppOperator(c.appId, c.appPassword, null,
                    getPackageName(), c.apiType));
        }

        APIPinManager pinManager = new APIPinManager(this, operators);

        // ---------------------------------------------------------------
        // MOBITEL → OTP / PIN flow
        // ---------------------------------------------------------------
        if (isMobitel) {
            if (group.mobitel == null) {
                Log.w("SearchTrains", "No Mobitel config for: " + serviceName);
                return;
            }
            SmsConfig c = group.mobitel;
            String message = c.text + c.charge;
            pinManager.notifyService(serviceName, mobitelCode, message, true, false);
            return;
        }

        // ---------------------------------------------------------------
        // DIALOG / HUTCH / AIRTEL / ETISALAT → NO / YES USSD dial dialog
        // ---------------------------------------------------------------
        SmsConfig config  = null;
        String ussdCode   = null;

        if (isDialog && group.dialog != null && dialogCode != null) {
            config   = group.dialog;
            ussdCode = dialogCode;
        } else if (isHutchAirtel && group.hutch != null && dialogCode != null) {
            /*config   = group.hutch;
            ussdCode = dialogCode;*/   // Hutch/Airtel share the Dialog USSD column

            SmsConfig c = group.hutch;
            String message = c.text + c.charge;
            pinManager.notifyService(serviceName, mobitelCode, message, false, true);
            return;
        }

        if (config == null || ussdCode == null) {
            Log.w("SearchTrains", "No USSD config for carrier: " + sp + " / service: " + serviceName);
            return;
        }

        //String message = config.text + config.charge;

        // Message = text from SmsGroupProvider + charge (e.g. "6LKR + Tax P/D")
        String message = "";  //String message = config.text + config.charge;

        if (Objects.equals(dialogCode, "#781*121#") || Objects.equals(mobitelCode, "#780*171#")){
            message = "Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#781*570#") || Objects.equals(mobitelCode, "#771*270#")){
            message = "Supiri App eke Pro Version eka Activate kara ganeemata kamathida?\n" + "6LKR + Tax P/D";
        }

        /*if (Objects.equals(dialogCode, "#780*751#") || Objects.equals(mobitelCode, "#780*751#")){
            message = "ලග්න පලාපල දිනපතා SMS මගින් දැන ගැනීමට කැමතිද?\n" + "6LKR + Tax P/D";
        }*/

        if (Objects.equals(dialogCode, "#780*844#")){
            message = "Do you like to SMS with your Partner, Crushes, Loved ones or Friends throughout the day for\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#775*743#") || Objects.equals(mobitelCode, "#775*743#")){
            message = "ඔබේ ආදරණියන් ලංකාවේ කොතැනක සිටියත් එසැනින් ඔබගේ ජංගම දුරකතනය හරහා දැනගන්න. ඔබේ පෙම්වතා-පෙම්වතිය,දුවා දරුවන් Phone එක Silent දාලද ? Number Busy ද ? මොන දේ උනත් ලංකාවේ කොහේ සිටියත් තත්පර 5න් SMS එකකින් හොයා ගන්න කැමති ද?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(mobitelCode, "#780*181#")){
            message = "Do you like to SMS with your Partner, Crushes, Loved ones or Friends throughout the day for\\n\" + \"6LKR + Tax P/D" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#781*117#")){
            message = "විශේෂිත ආහාර වට්ටෝරු SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#780*591#") || Objects.equals(mobitelCode, "#771*203#")){
            message = "ලොතරැයි ජය ගැනීමට, ජය අංක දැනගැනීමට කැමතිද?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#780*942#") || Objects.equals(mobitelCode, "#780*942#")){
            message = "දිනපතා රාහු කාලය SMS මගින් දැන ගැනීමට කැමති ද?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#780*952#") || Objects.equals(mobitelCode, "#780*952#")){
            message = "දරුවාගේ පෝෂණය, දරුවාගේ මානසික වර්ධනය, ගර්භණී සමය ගැන උපදෙස් SMS මගින් ලබා ගැනීමට කැමතිද?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#780*975#")){
            message = "දිනපතා හිතට වදින වදන්  SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "6LKR + Tax P/D";
        }

        if (Objects.equals(dialogCode, "#781*122#")){
            message = "දිනපතා ආදර වදන්  SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "6LKR + Tax P/D";
        }

        pinManager.notifyService(serviceName, ussdCode, message, false, false);
    }

    // -------------------------------------------------------------------------

    public void loadAds() {
        // Ads disabled
    }

    public void openDialog() {
        DatePickerDialog.OnDateSetListener listener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                select_date.setText(String.format(Locale.getDefault(),
                        "%02d/%02d/%04d", dayOfMonth, month + 1, year));
            }
        };
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, listener,
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH))
                .show();
    }

    @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {}
    @Override public void onNothingSelected(AdapterView<?> parent) {}

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.main) {
            startActivity(new Intent(this, SearchTrains.class)); finish();
        } else if (id == R.id.station) {
            startActivity(new Intent(this, SearchStation.class)); finish();
        } else if (id == R.id.tickets) {
            startActivity(new Intent(this, ActivityTicket.class)); finish();
        } else if (id == R.id.ticketsS) {
            startActivity(new Intent(this, ActivityTicketReserved.class)); finish();
        } else if (id == R.id.share) {
            Intent si = new Intent(Intent.ACTION_SEND);
            si.putExtra(Intent.EXTRA_TEXT,
                    "https://play.google.com/store/apps/details?id=com.universl.railwayapp");
            si.setType("text/plain");
            startActivity(Intent.createChooser(si, "Share via"));
        } else if (id == R.id.rate) {
            rate();
        }
        return true;
    }

    public void rate() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setIcon(R.mipmap.ic_launcher)
                .setTitle(R.string.app_name)
                .setMessage("Do you like this app?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=com.universl.railwayapp")));
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=com.universl.railwayapp")));
                    }
                })
                .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                .create().show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == MessageManager.ACTION_CALL_CODE) {
            startActivity(MessageManager.getUSSDIntent());
        }
    }
}