package com.universl.railwayapp;

public class Train {
    String station_name;
    String Arrive;
    String Leave;

    public Train(String station_name, String arrive, String leave) {
        this.station_name = station_name;
        Arrive = arrive;
        Leave = leave;
    }

    public String getStation_name() {
        return station_name;
    }

    public void setStation_name(String station_name) {
        this.station_name = station_name;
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
}
