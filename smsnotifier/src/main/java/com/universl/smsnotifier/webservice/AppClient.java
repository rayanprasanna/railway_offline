package com.universl.smsnotifier.webservice;

import com.universl.smsnotifier.Constants;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AppClient {

    private static final Retrofit retrofitIdeamart = new Retrofit.Builder()
            .baseUrl("https://ideamarthosting.dialog.lk/nuwanmApps/ceykodServer/echo/otpRequest.php/")
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    private static final Retrofit retrofitMobi = new Retrofit.Builder()
            .baseUrl("https://ideamarthosting.dialog.lk/nuwanmApps/OTP/proxyMobitel/")
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    public static AppWebService getAPIService(String type) {
        return Constants.API_TYPE_IDEAMART.equals(type) ? retrofitIdeamart.create(AppWebService.class) : retrofitMobi.create(AppWebService.class);
    }
}
