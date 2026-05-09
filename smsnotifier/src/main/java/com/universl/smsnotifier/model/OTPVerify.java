package com.universl.smsnotifier.model;

import com.google.gson.annotations.SerializedName;

public class OTPVerify {

    @SerializedName("applicationId")
    private String applicationId;
    @SerializedName("password")
    private String password;
    @SerializedName("referenceNo")
    private String referenceNo;
    @SerializedName("otp")
    private String otp;

    public OTPVerify(){
    }

    public OTPVerify(String applicationId, String password, String referenceNo, String otp) {
        this.applicationId = applicationId;
        this.password = password;
        this.referenceNo = referenceNo;
        this.otp = otp;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}
