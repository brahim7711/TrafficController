package com.hrameeb.bigdata.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Random;

public class Vehicle {
    private String vehicleId;
    private VehicleType vehicleType;
    private Coordinate coordinate;
    private double speed;
    private double heading;
    private String roadId;

    public Vehicle(String vehicleId, VehicleType vehicleType, Coordinate coordinate, double speed, double heading, String roadId) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.coordinate = coordinate;
        this.speed = speed;
        this.heading = heading;
        this.roadId = roadId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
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

    public String getRoadId() {
        return roadId;
    }

    public void setRoadId(String roadId) {
        this.roadId = roadId;
    }

    private Random rnd = new Random();

    public void move() {

        // Variación de velocidad (-2 a +2 km/h)
        if (speed!=0) speed += rnd.nextInt(5) - 2;
        // Limitar velocidad
        if (speed < 0) {
            speed = 0;
        }

        if (speed > 120) {
            speed = 120;
        }

        // Variación de dirección (-3º a +3º)
        heading += rnd.nextInt(7) - 3;

        // Mantener el heading entre 0 y 359
        if (heading < 0) {
            heading += 360;
        }

        if (heading >= 360) {
            heading -= 360;
        }

        // Pasar km/h a m/s
        double meters = speed / 3.6;

        // Convertir a radianes
        double radians = Math.toRadians(heading);

        // Desplazamiento en metros
        double north = meters * Math.cos(radians);
        double east = meters * Math.sin(radians);

        // Conversión aproximada a grados
        double deltaLat = north / 111320.0;

        double deltaLon = east /
                (111320.0 * Math.cos(Math.toRadians(coordinate.latitude())));

        coordinate = new Coordinate(
                coordinate.latitude() + deltaLat,
                coordinate.longitude() + deltaLon
        );
    }
    public TrafficEvent toTrafficEvent(){
        TrafficEvent event = new TrafficEvent();
        event.setVehicle(vehicleId);
        event.setCoordinate(coordinate);
        if (speed>0){
            event.setEngineOn(true);
        }else{
            event.setEngineOn(false);
        }
        event.setHeading(heading);
        event.setSpeed(speed);
        event.setTimestamp(event.getTimestamp());
        event.setRoadId(roadId);


        return event;

    }
}
