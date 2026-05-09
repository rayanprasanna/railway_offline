package com.universl.smsnotifier;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

import java.util.List;

/**
 * Created by Tharindu on 12/21/2018.
 */

public class AppSMSSender extends SMSSender {

    public AppSMSSender(Activity activity, List<MessageOperator> messageOperators) {
        super(activity, messageOperators);
    }

    public AppSMSSender(Activity activity, List<MessageOperator> messageOperators, Param param) {
        super(activity, messageOperators, param);
    }

    @Override
    public void smsNotify(String alertMsg, String alertTitle) {
        MessageOperator selectedOperator = getSelectedOperator();
        if (selectedOperator != null) {
            if (selectedOperator.getAlertMsg() != null) {
                alert(alertTitle, selectedOperator.getAlertMsg(), selectedOperator);
            } else {
                alert(alertTitle, alertMsg, selectedOperator);
            }
        }
    }

    @Override
    protected void sendSms(String number, String regMsg) {
        Uri uri = Uri.parse("smsto:" + number );
        Intent intent = new Intent(Intent.ACTION_SENDTO, uri);
        intent.putExtra("sms_body", regMsg);
        activity.startActivity(intent);
    }

    @Override
    public void sendDirectMsg() {
        MessageOperator selectedOperator = getSelectedOperator();
        sendSms(selectedOperator.getNumber(), selectedOperator.getSmsMsg());
    }
}
