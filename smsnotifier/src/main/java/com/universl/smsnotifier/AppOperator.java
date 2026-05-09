package com.universl.smsnotifier;

public class AppOperator {
    private String appId;
    private String password;
    private String appHash;
    private String appCode;
    private String provider;

    public AppOperator(String appId, String password, String appHash,String appCode, String provider) {
        this.appId = appId;
        this.password = password;
        this.appHash = appHash;
        this.appCode = appCode;
        this.provider = provider;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAppHash() {
        return appHash;
    }

    public void setAppHash(String appHash) {
        this.appHash = appHash;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getProvider() {
        return provider;
    }
}
