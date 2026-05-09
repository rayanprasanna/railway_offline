package com.universl.railwayapp.modal;

public class SmsConfig {
    public String text;
    public String charge;
    public String appId;
    public String appPassword;
    public String apiType;

    public SmsConfig(String text, String charge,
                          String appId, String appPassword,
                          String apiType) {
        this.text = text;
        this.charge = charge;
        this.appId = appId;
        this.appPassword = appPassword;
        this.apiType = apiType;
    }
}

