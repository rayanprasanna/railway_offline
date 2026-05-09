package com.universl.smsnotifier;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.telephony.TelephonyManager;

/**
 * Created by Tharindu on 3/9/2019.
 */

public class SMSNotifireUtils {
    public static String getServiceProvider(Activity activity) {

        TelephonyManager manager = (TelephonyManager) activity.getSystemService(Context.TELEPHONY_SERVICE);
        String carrierName = manager.getSimOperatorName();
        return carrierName;
    }

    public static String getApiType(String phoneNo) {
        if (phoneNo != null && phoneNo.length() > 4) {
            String provider = Constants.MOBI_PREFIX_LIST.contains(phoneNo.substring(0, 2)) ? Constants.API_TYPE_MOBI : Constants.API_TYPE_IDEAMART;
            Log.d("Provider", provider);
            return provider;
        }
        return "";
    }
}
