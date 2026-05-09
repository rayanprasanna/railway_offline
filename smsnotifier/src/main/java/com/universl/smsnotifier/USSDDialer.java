package com.universl.smsnotifier;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

import androidx.appcompat.app.AlertDialog;

import java.util.List;

/**
 * USSDDialer – opens the system Dialer (ACTION_DIAL) with a USSD code.
 *
 * Changes from previous version:
 *  - Removed CALL_PHONE permission checks (ACTION_DIAL requires none).
 *  - alert() now shows NO (dismiss) / YES (dial) buttons in that order.
 *  - sendSms() and sendDirectMsg() use ACTION_DIAL instead of ACTION_CALL.
 */
public class USSDDialer extends SMSSender {

    public USSDDialer(Activity activity, List<MessageOperator> messageOperators, Param param) {
        super(activity, messageOperators, param);
    }

    public USSDDialer(Activity activity, List<MessageOperator> messageOperators) {
        super(activity, messageOperators);
    }

    @Override
    public void smsNotify(String alertMsg, String alertTitle) {
        MessageOperator selectedOperator = getSelectedOperator();
        if (selectedOperator != null) {
            String msg = (selectedOperator.getAlertMsg() != null)
                    ? selectedOperator.getAlertMsg()
                    : alertMsg;
            alert(alertTitle, msg, selectedOperator);
        }
    }

    @Override
    protected void sendSms(String number, String regMsg) {
        activity.startActivity(getUSSDIntent(regMsg));
    }

    @Override
    public void sendDirectMsg() {
        MessageOperator selectedOperator = getSelectedOperator();
        if (selectedOperator != null) {
            sendSms(selectedOperator.getNumber(), selectedOperator.getSmsMsg());
        }
    }

    /**
     * Returns an ACTION_DIAL Intent pre-populated with the USSD code.
     * No CALL_PHONE permission is required.
     */
    public static Intent getUSSDIntent(String ussdCode) {
        return new Intent(Intent.ACTION_DIAL, ussdToDialUri(ussdCode));
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private static Uri ussdToDialUri(String ussd) {
        StringBuilder sb = new StringBuilder();
        if (!ussd.startsWith("tel:")) {
            sb.append("tel:");
        }
        for (char c : ussd.toCharArray()) {
            if (c == '#') {
                sb.append(Uri.encode("#"));
            } else {
                sb.append(c);
            }
        }
        return Uri.parse(sb.toString());
    }
}