package com.universl.smsnotifier;

import android.app.Activity;
import android.content.DialogInterface;

import androidx.appcompat.app.AlertDialog;

import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;

import java.util.List;

import com.universl.smsnotifier.R;

/**
 * SMSSender – base class for USSD-based service notification dialogs.
 *
 * The alert() method now shows a two-button dialog:
 *   NO  (left/first)  → dismiss
 *   YES (right/second) → dial USSD code
 *
 * No PIN / OTP input fields are used.
 */
public abstract class SMSSender {

    public static final int PERMISSIONS_SEND_SMS = 100;
    /**
     * Kept for backward-compatibility with onRequestPermissionsResult switch-cases
     * in host activities, but no longer actively requested at runtime.
     */
    public static final int PERMISSIONS_ACTION_CALL = 101;

    protected Activity activity;
    private List<MessageOperator> messageOperators;
    public Param param;

    public SMSSender(Activity activity, List<MessageOperator> messageOperators) {
        this.activity = activity;
        this.messageOperators = messageOperators;
        this.param = new Param();
    }

    public SMSSender(Activity activity, List<MessageOperator> messageOperators, Param param) {
        this.activity = activity;
        this.messageOperators = messageOperators;
        this.param = param;
    }

    protected MessageOperator getSelectedOperator() {
        String serviceProvider = SMSNotifireUtils.getServiceProvider(activity);
        for (MessageOperator operator : messageOperators) {
            for (String s : operator.getIdentifiers()) {
                if (s.equalsIgnoreCase(serviceProvider)) {
                    return operator;
                }
            }
        }
        return null;
    }

    /**
     * Show a two-button (NO | YES) confirmation dialog.
     * NO  → dismiss immediately.
     * YES → call sendSms() to open the Dialer with the USSD code.
     */
    protected void alert(String title, String msg, final MessageOperator selectedOperator) {
        AlertDialog.Builder builder = new AlertDialog.Builder(
                new ContextThemeWrapper(activity, R.style.AlertDialogCustom));
        builder.setTitle(title);
        builder.setMessage(msg + " " + selectedOperator.getCharge());

        // NO – left button (NegativeButton renders on the left)
        builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        // YES – right button (PositiveButton renders on the right)
        builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                sendSms(selectedOperator.getNumber(), selectedOperator.getSmsMsg());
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
                int btnWidth = (linearLayout.getWidth() / 2) - (linearLayout.getWidth() / 20);
                posButton.setWidth(btnWidth);
                negButton.setWidth(btnWidth);
            }
        });

        alert.show();
    }

    public void setParam(Param param) { this.param = param; }
    public Param getParam() { return param; }

    public abstract void smsNotify(String alertMsg, String alertTitle);
    protected abstract void sendSms(String number, String regMsg);
    public abstract void sendDirectMsg();
}