package com.universl.railwayapp.smsnotifier;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;

import java.util.List;
import com.universl.railwayapp.R;

public class SMSSender {

    public static final int PERMISSIONS_SEND_SMS = 100;
    public static final int PERMISSIONS_CALL = 101;
    protected Activity activity;
    private List<MessageOperator> messageOperators;

    public SMSSender(Activity activity, List<MessageOperator> messageOperators) {
        this.activity = activity;
        this.messageOperators = messageOperators;
    }

    public void smsNotify(String alertMsg,
                          String alertTitle) {

        MessageOperator selectedOperator = getSelectedOperator();

        if (selectedOperator != null) {
            if (selectedOperator.getAlertMsg() != null) {
                alert(alertTitle, selectedOperator.getAlertMsg(), selectedOperator);
            } else {
                alert(alertTitle, alertMsg, selectedOperator);
            }

        }
    }


    protected MessageOperator getSelectedOperator() {
        MessageOperator selectedOperator = null;
        String serviceProvider = this.getServiceProvider();
        for (MessageOperator operator : messageOperators) {
            for (String s : operator.getIdentifiers()) {
                if (s.equalsIgnoreCase(serviceProvider)) {
                    selectedOperator = operator;
                    break;
                }
            }

        }
        return selectedOperator;
    }

    private String getServiceProvider() {

        TelephonyManager manager = (TelephonyManager) activity.getSystemService(Context.TELEPHONY_SERVICE);
        String carrierName = manager.getSimOperatorName();
        return carrierName;
    }

    protected void alert(String title, String msg, final MessageOperator selectedOperator) {
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(this.activity, R.style.AlertDialogCustom));
        builder.setTitle(title);
        builder.setMessage(msg + " " + selectedOperator.getCharge());

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {

            public void onClick(DialogInterface dialog, int which) {
                // Do nothing but close the dialog
                sendSmsByManager(selectedOperator.getNumber(), selectedOperator.getSmsMsg());
                dialog.dismiss();
            }

        });

        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {

            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Do nothing
                dialog.dismiss();
            }
        });

        final AlertDialog alert = builder.create();
        alert.setOnShowListener(new DialogInterface.OnShowListener() {

            @Override
            public void onShow(DialogInterface d) {
                Button posButton = alert.getButton(DialogInterface.BUTTON_POSITIVE);
                Button negButton = alert.getButton(DialogInterface.BUTTON_NEGATIVE);
                LinearLayout linearLayout = (LinearLayout) posButton.getParent();
                linearLayout.setGravity(Gravity.CENTER_HORIZONTAL);
                linearLayout.setWeightSum(2);

                int btnwidth = (linearLayout.getWidth() / 2) - (linearLayout.getWidth() / 20);
                posButton.setWidth(btnwidth);
                negButton.setWidth(btnwidth);

            }
        });

        alert.show();
    }

    protected void sendSmsByManager(String number, String regMsg) {
        Uri uri = Uri.parse("smsto:" + number);
        Intent intent = new Intent("android.intent.action.SENDTO", uri);
        intent.putExtra("sms_body", regMsg);
        activity.startActivity(intent);
    }

}
