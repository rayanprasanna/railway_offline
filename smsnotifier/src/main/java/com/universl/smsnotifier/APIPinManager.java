package com.universl.smsnotifier;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.universl.smsnotifier.model.ApplicationMetaData;
import com.universl.smsnotifier.model.OTPRequest;
import com.universl.smsnotifier.model.OTPResponse;
import com.universl.smsnotifier.model.OTPVerify;
import com.universl.smsnotifier.webservice.AppClient;

import java.util.List;

import com.universl.smsnotifier.R;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * APIPinManager
 *
 * Mobitel users      → OTP / PIN flow (phone number input → receive PIN → verify)
 * All other carriers → Simple NO / YES dialog that opens ACTION_DIAL with the USSD code
 *                      (no sensitive Android permissions required)
 */
public class APIPinManager {

    private final Context context;
    private final List<AppOperator> appOperators;
    private String refNo;
    private String phoneNumber;
    private ProgressDialog progress;

    public APIPinManager(Context context, List<AppOperator> appOperators) {
        this.context = context;
        this.appOperators = appOperators;
        initProgress();
    }

    // =========================================================================
    // PUBLIC ENTRY POINTS
    // =========================================================================

    /**
     * Called from SearchTrains.smsNotify().
     *
     * @param title       Dialog / service title shown to the user
     * @param ussdCode    USSD code for Dialog/Hutch/Airtel/Etisalat (may be null for Mobitel path)
     * @param message     Human-readable message shown in the dialog body
     * @param isMobitel   true  → show OTP/PIN flow
     *                    false → show NO/YES USSD dial dialog
     */
    public void notifyService(String title, String ussdCode, String message, boolean isMobitel, boolean isHutchAirtel) {
        if (isMobitel) {
            showOtpDialog(title, message);
        } else if (isHutchAirtel){
            showOtpDialog(title, message);
        } else {
            showUssdDialog(title, ussdCode, message);
        }
    }

    // =========================================================================
    // MOBITEL — OTP / PIN FLOW  (original behavior, unchanged)
    // =========================================================================

    private void showOtpDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View viewInflated = LayoutInflater.from(context).inflate(R.layout.dialog_pin, null);
        viewInflated.setPadding(10, 10, 10, 10);

        final EditText pinText       = viewInflated.findViewById(R.id.pinText);
        final TextView titleText     = viewInflated.findViewById(R.id.alertTitleTextView);
        final EditText phoneText     = viewInflated.findViewById(R.id.phoneText);
        final Button  pinReqButton   = viewInflated.findViewById(R.id.pinReqButton);
        final Button  regButton      = viewInflated.findViewById(R.id.regButton);
        final TextView alertMsgText  = viewInflated.findViewById(R.id.alertMsgTextView);

        titleText.setText(title);
        alertMsgText.setText(message);

        builder.setView(viewInflated);
        builder.setCancelable(false);
        builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        final AlertDialog alertDialog = builder.show();

        pinReqButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                requestPin(phoneText.getText().toString(), pinText);
            }
        });

        regButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                verifyPin(pinText.getText().toString(), alertDialog);
            }
        });
    }

    private void requestPin(final String phoneNo, final EditText pinText) {
        progress.show();
        AppOperator appOperator = getSelectedOperator(phoneNo);
        Log.d("Operator", String.valueOf(appOperator));
        if (appOperator == null) {
            Toast.makeText(context, "Invalid Phone Number!", Toast.LENGTH_LONG).show();
            progress.dismiss();
            return;
        }
        OTPRequest otpRequest = new OTPRequest(
                appOperator.getAppId(),
                appOperator.getPassword(),
                Constants.PHONE_PREFIX + phoneNo,
                appOperator.getAppHash());
        otpRequest.setApplicationMetaData(new ApplicationMetaData(
                Constants.MOBILE_APP,
                android.os.Build.MODEL,
                Constants.ANDROID_OS_PREFIX + android.os.Build.VERSION.SDK_INT,
                Constants.APP_CODE_PREFIX + appOperator.getAppCode()));

        AppClient.getAPIService(SMSNotifireUtils.getApiType(phoneNo))
                .registerApp(otpRequest)
                .enqueue(new Callback<OTPResponse>() {
                    @Override
                    public void onResponse(Call<OTPResponse> call, Response<OTPResponse> response) {
                        progress.dismiss();
                        if (response.isSuccessful() && response.body() != null) {
                            OTPResponse res = response.body();
                            if (Constants.API_SUCCESS_CODE.equals(res.getStatusCode())) {
                                refNo = res.getReferenceNo();
                                phoneNumber = phoneNo;
                                pinText.requestFocus();
                                Toast.makeText(context, "You will receive pin No shortly",
                                        Toast.LENGTH_LONG).show();
                            } else {
                                Toast.makeText(context,
                                        "Pin Request failed. " + res.getStatusDetail(),
                                        Toast.LENGTH_LONG).show();
                            }
                        } else {
                            Toast.makeText(context, "Pin Request failed!!!", Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<OTPResponse> call, Throwable t) {
                        progress.dismiss();
                        Toast.makeText(context, "Request Internet Connection!", Toast.LENGTH_LONG).show();
                        Log.d("msg", t.getMessage());
                    }
                });
    }

    private void verifyPin(String pin, final AlertDialog alertDialog) {
        progress.show();
        AppOperator appOperator = getSelectedOperator(phoneNumber);
        if (appOperator == null) {
            Toast.makeText(context, "Invalid Phone Number!", Toast.LENGTH_LONG).show();
            progress.dismiss();
            return;
        }
        AppClient.getAPIService(SMSNotifireUtils.getApiType(phoneNumber))
                .verifyPin(new OTPVerify(
                        appOperator.getAppId(),
                        appOperator.getPassword(),
                        refNo,
                        pin))
                .enqueue(new Callback<OTPResponse>() {
                    @Override
                    public void onResponse(Call<OTPResponse> call, Response<OTPResponse> response) {
                        progress.dismiss();
                        if (response.isSuccessful() && response.body() != null) {
                            OTPResponse res = response.body();
                            if (Constants.API_SUCCESS_CODE.equals(res.getStatusCode())) {
                                Toast.makeText(context,
                                        "You have registered to the sms notification service.",
                                        Toast.LENGTH_LONG).show();
                                alertDialog.dismiss();
                            } else {
                                Toast.makeText(context,
                                        "Pin verification failed. " + res.getStatusDetail(),
                                        Toast.LENGTH_LONG).show();
                            }
                        } else {
                            Toast.makeText(context, "Pin verification failed!", Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<OTPResponse> call, Throwable t) {
                        progress.dismiss();
                        Toast.makeText(context, "Pin verification failed!", Toast.LENGTH_LONG).show();
                    }
                });
    }

    private AppOperator getSelectedOperator(String phoneNo) {
        for (AppOperator op : appOperators) {
            Log.d("Operator", op.getProvider());
            if (SMSNotifireUtils.getApiType(phoneNo).equals(op.getProvider())) {
                return op;
            }
        }
        return null;
    }

    private void initProgress() {
        progress = new ProgressDialog(context);
        progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progress.setMax(100);
        progress.setMessage("Processing...");
        progress.setIndeterminate(true);
        progress.setCanceledOnTouchOutside(false);
    }

    // =========================================================================
    // DIALOG / HUTCH / AIRTEL / ETISALAT — NO / YES USSD DIAL DIALOG
    // =========================================================================

    private void showUssdDialog(String title, final String ussdCode, String message) {
        if (ussdCode == null || ussdCode.isEmpty()) {
            Log.w("APIPinManager", "No USSD code provided – skipping dialog.");
            return;
        }

        String displayMessage = (message != null && !message.isEmpty()) ? message : ussdCode;

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title);
        builder.setMessage(displayMessage);
        builder.setCancelable(false);

        // NO — left button, dismiss only
        builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        // YES — right button, open Dialer with USSD code
        builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                dialUssd(ussdCode);
            }
        });

        builder.show();
    }

    private void dialUssd(String ussdCode) {
        try {
            Intent intent = new Intent(Intent.ACTION_DIAL, ussdToDialUri(ussdCode));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Exception e) {
            Log.e("APIPinManager", "Failed to open dialer: " + e.getMessage());
        }
    }

    private static Uri ussdToDialUri(String ussd) {
        StringBuilder sb = new StringBuilder();
        if (!ussd.startsWith("tel:")) sb.append("tel:");
        for (char c : ussd.toCharArray()) {
            if (c == '#') sb.append(Uri.encode("#"));
            else sb.append(c);
        }
        return Uri.parse(sb.toString());
    }
}