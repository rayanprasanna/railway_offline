package com.universl.railwayapp.smsnotifier;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.List;

public class USSDDialar extends SMSSender{

    public USSDDialar(Activity activity, List<MessageOperator> messageOperators) {
        super(activity, messageOperators);
        // TODO Auto-generated constructor stub
    }

    public Intent getUSSDIntent(String regMsg) {
        Intent callIntent = new Intent(Intent.ACTION_CALL, ussdToCallableUri(regMsg));
        return callIntent;
    }

    private static Uri ussdToCallableUri(String ussd) {

        StringBuilder uriString = new StringBuilder();

        if (!ussd.startsWith("tel:"))
            uriString.append("tel:");

        for (char c : ussd.toCharArray()) {

            if (c == '#')
                uriString.append(Uri.encode("#"));
            else
                uriString.append(c);
        }

        return Uri.parse(uriString.toString());
    }

    public void smsNotify(String alertMsg, String alertTitle) {
        MessageOperator selectedOperator = this.getSelectedOperator();
        if(selectedOperator != null) {
            if(ContextCompat.checkSelfPermission(this.activity.getApplicationContext(), "android.permission.CALL_PHONE") != 0) {
                ActivityCompat.requestPermissions(this.activity, new String[]{"android.permission.CALL_PHONE"}, PERMISSIONS_CALL);
            } else if(selectedOperator.getAlertMsg() != null) {
                this.alert(alertTitle, selectedOperator.getAlertMsg(), selectedOperator);
            } else {
                this.alert(alertTitle, alertMsg, selectedOperator);
            }
        }

    }

    protected void sendSmsByManager(String number, String regMsg) {
        this.activity.startActivity(getUSSDIntent(regMsg));
    }

}
