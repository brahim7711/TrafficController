package com.hrameeb.bigdata.model;

public class TrafficEvent {
    private String vehicle;
    private Coordinate coordinate;
    private double speed;
    private double heading;
    private String timestamp;
    private boolean engineOn;
    private String roadId;

    public TrafficEvent() {
    }

    public TrafficEvent(String vehicle, Coordinate coordinate, double speed, double heading, String timestamp, boolean engineOn, String roadId) {
        this.vehicle = vehicle;
        this.coordinate = coordinate;
        this.speed = speed;
        this.heading = heading;
        this.timestamp = timestamp;
        this.engineOn = engineOn;
        this.roadId = roadId;
    }

    public String getVehicle() {
        return vehicle;
    }

    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getHeading() {
        return heading;
    }

    public void setHeading(double heading) {
        this.heading = heading;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isEngineOn() {
        return engineOn;
    }

    public void setEngineOn(boolean engineOn) {
        this.engineOn = engineOn;
    }

    public String getRoadId() {
        return roadId;
    }

    public void setRoadId(String roadId) {
        this.roadId = roadId;
    }
}
