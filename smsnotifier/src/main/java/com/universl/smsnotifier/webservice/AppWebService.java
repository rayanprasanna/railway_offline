package com.universl.smsnotifier.webservice;

import com.universl.smsnotifier.model.OTPRequest;
import com.universl.smsnotifier.model.OTPResponse;
import com.universl.smsnotifier.model.OTPVerify;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface AppWebService {

    @Headers("Content-Type: application/json")
    @POST("request/")
    Call<OTPResponse> registerApp(@Body OTPRequest otpRequest);

    @Headers("Content-Type: application/json")
    @POST("verify/")
    Call<OTPResponse> verifyPin(@Body OTPVerify otpVerify);

}
