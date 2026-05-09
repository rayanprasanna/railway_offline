package com.universl.smsnotifier.model;

import com.google.gson.annotations.SerializedName;

public class OTPResponse {
    @SerializedName("statusCode")
    private String statusCode;
    @SerializedName("statusDetail")
    private String statusDetail;
    @SerializedName("referenceNo")
    private String referenceNo;
    @SerializedName("version")
    private String version;

    public OTPResponse() {
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusDetail() {
        return statusDetail;
    }

    public void setStatusDetail(String statusDetail) {
        this.statusDetail = statusDetail;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
