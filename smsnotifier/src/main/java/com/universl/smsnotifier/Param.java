package com.universl.smsnotifier;

/**
 * Created by Tharindu on 12/21/2018.
 */

public class Param {

    private String positiveBtnValue;
    private String negativeBtnValue;

    public Param() {
        positiveBtnValue = "Yes";
        negativeBtnValue = "No";
    }

    public Param(String positiveBtnValue, String negativeBtnValue) {
        this.positiveBtnValue = positiveBtnValue;
        this.negativeBtnValue = negativeBtnValue;
    }

    public void setNegativeBtnValue(String negativeBtnValue) {
        this.negativeBtnValue = negativeBtnValue;
    }

    public String getNegativeBtnValue() {
        return negativeBtnValue;
    }

    public void setPositiveBtnValue(String positiveBtnValue) {
        this.positiveBtnValue = positiveBtnValue;
    }

    public String getPositiveBtnValue() {
        return positiveBtnValue;
    }
}
