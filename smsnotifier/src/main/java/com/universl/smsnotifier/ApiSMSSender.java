package com.universl.smsnotifier;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.telephony.SmsManager;
import android.widget.Toast;

import java.util.List;

/**
 * Created by Tharindu on 12/21/2018.
 */

public class ApiSMSSender extends SMSSender {
    public ApiSMSSender(Activity activity, List<MessageOperator> messageOperators) {
        super(activity, messageOperators);
    }

    public ApiSMSSender(Activity activity, List<MessageOperator> messageOperators, Param param) {
        super(activity, messageOperators, param);
    }

    public void smsNotify(String alertMsg,
                          String alertTitle) {

        MessageOperator selectedOperator = getSelectedOperator();

        if (selectedOperator != null) {
            if (ContextCompat.checkSelfPermission(activity.getApplicationContext(), Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
                /*if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.SEND_SMS)) {
                } else {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, PERMISSIONS_SEND_SMS);
                }*/
                ActivityCompat.requestPermissions(activity, new String[]{Manifest.permission.SEND_SMS}, PERMISSIONS_SEND_SMS);
            } else {
                if (selectedOperator.getAlertMsg() != null) {
                    alert(alertTitle, selectedOperator.getAlertMsg(), selectedOperator);
                } else {
                    alert(alertTitle, alertMsg, selectedOperator);
                }

            }
        }
    }

    protected void sendSms(String number, String regMsg) {
        try {
            // Get the default instance of the SmsManager
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(number, null, regMsg, null, null);
            Toast.makeText(activity, "Your sms has been sent.", Toast.LENGTH_LONG).show();
        } catch (Exception ex) {
            Toast.makeText(activity, "Sms sending failed..." + ex, Toast.LENGTH_LONG).show();
            ex.printStackTrace();
        }
    }

    @Override
    public void sendDirectMsg() {
        if (ContextCompat.checkSelfPermission(activity.getApplicationContext(), Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(activity, new String[]{Manifest.permission.SEND_SMS}, PERMISSIONS_SEND_SMS);
        } else {
            MessageOperator selectedOperator = getSelectedOperator();
            sendSms(selectedOperator.getNumber(), selectedOperator.getSmsMsg());
        }
    }
}
