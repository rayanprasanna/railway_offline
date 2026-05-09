package com.universl.railwayapp.modal;

public class SmsGroup {
    public SmsConfig mobitel;
    public SmsConfig dialog;
    public SmsConfig hutch;

    public SmsGroup(SmsConfig mobitel,
                    SmsConfig dialog,
                    SmsConfig hutch) {
        this.mobitel = mobitel;
        this.dialog = dialog;
        this.hutch = hutch;
    }
}

