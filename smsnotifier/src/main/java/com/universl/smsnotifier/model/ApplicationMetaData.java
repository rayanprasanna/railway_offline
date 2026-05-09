package com.universl.smsnotifier.model;

import com.google.gson.annotations.SerializedName;

public class ApplicationMetaData {
    @SerializedName("client")
    private String client;
    @SerializedName("device")
    private String device;
    @SerializedName("os")
    private String os;
    @SerializedName("appCode")
    private String appCode;

    public ApplicationMetaData() {
    }

    public ApplicationMetaData(String client, String device, String os, String appCode) {
        this.client = client;
        this.device = device;
        this.os = os;
        this.appCode = appCode;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }
}
