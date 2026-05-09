package com.universl.smsnotifier.model;

import com.google.gson.annotations.SerializedName;

public class OTPRequest {
    @SerializedName("applicationId")
    private String applicationId;
    @SerializedName("password")
    private String password;
    @SerializedName("subscriberId")
    private String subscriberId;
    @SerializedName("applicationHash")
    private String applicationHash;
    @SerializedName("applicationMetaData")
    private ApplicationMetaData applicationMetaData;

    public OTPRequest() {
    }

    public OTPRequest(String applicationId, String password, String subscriberId, String applicationHash) {
        this.applicationId = applicationId;
        this.password = password;
        this.subscriberId = subscriberId;
        this.applicationHash = applicationHash;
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

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getApplicationHash() {
        return applicationHash;
    }

    public void setApplicationHash(String applicationHash) {
        this.applicationHash = applicationHash;
    }

    public void setApplicationMetaData(ApplicationMetaData applicationMetaData) {
        this.applicationMetaData = applicationMetaData;
    }

    public ApplicationMetaData getApplicationMetaData() {
        return applicationMetaData;
    }
}
