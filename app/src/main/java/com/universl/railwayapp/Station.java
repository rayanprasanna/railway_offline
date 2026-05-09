package com.universl.railwayapp;

public class  Station {
    String Num;
    String station_name;
    String From;
    String To;
    String Arrive;
    String Leave;
    String Day;
    String Daily;
    String Classes;

    public Station(String station_name, String from, String to, String arrive, String leave, String day, String daily, String num, String classes) {
        this.station_name = station_name;
        From = from;
        To = to;
        Arrive = arrive;
        Leave = leave;
        Day = day;
        Daily = daily;
        Num = num;
        Classes = classes;
    }

    public String getNum() {
        return Num;
    }

    public void setNum(String num) {
        Num = num;
    }

    public String getDaily() {
        return Daily;
    }

    public void setDaily(String daily) {
        Daily = daily;
    }

    public String getClasses() {
        return Classes;
    }

    public void setClasses(String classes) {
        Classes = classes;
    }

    public String getStation_name() {
        return station_name;
    }

    public void setStation_name(String station_name) {
        this.station_name = station_name;
    }

    public String getFrom() {
        return From;
    }

    public void setFrom(String from) {
        From = from;
    }

    public String getTo() {
        return To;
    }

    public void setTo(String to) {
        To = to;
    }

    public String getArrive() {
        return Arrive;
    }

    public void setArrive(String arrive) {
        Arrive = arrive;
    }

    public String getLeave() {
        return Leave;
    }

    public void setLeave(String leave) {
        Leave = leave;
    }

    public String getDay() {
        return Day;
    }

    public void setDay(String day) {
        Day = day;
    }

}
