package com.hrameeb.bigdata.simulator;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.hrameeb.bigdata.model.Coordinate;
import com.hrameeb.bigdata.model.TrafficEvent;
import com.hrameeb.bigdata.model.Vehicle;
import com.hrameeb.bigdata.model.VehicleType;
import com.hrameeb.bigdata.service.ProducerService;

import java.util.List;
import java.util.Random;

public class TrafficSimulator {

    private final ProducerService producerService;

    Random rnd = new Random();

    public TrafficSimulator(ProducerService producerService) {
        this.producerService = producerService;
    }

    Vehicle vehicle1 = new Vehicle("Vehiculo1", VehicleType.CAR,new Coordinate(41.61611,0.92),84,45,"Road1");
    Vehicle vehicle2 = new Vehicle("Vehiculo2", VehicleType.CAR,
            new Coordinate(41.61645, 0.92035), 78, 60, "Road1");

    Vehicle vehicle3 = new Vehicle("Vehiculo3", VehicleType.CAR,
            new Coordinate(41.61680, 0.92070), 72, 45, "Road1");

    Vehicle vehicle4 = new Vehicle("Vehiculo4", VehicleType.TRUCK,
            new Coordinate(41.61720, 0.92110), 68, 45, "Road2");

    Vehicle vehicle5 = new Vehicle("Vehiculo5", VehicleType.BUS,
            new Coordinate(41.61760, 0.92155), 65, 45, "Road1");

    Vehicle vehicle6 = new Vehicle("Vehiculo6", VehicleType.CAR,
            new Coordinate(41.61800, 0.92200), 90, 50, "Road1");

    Vehicle vehicle7 = new Vehicle("Vehiculo7", VehicleType.AMBULANCE,
            new Coordinate(41.61840, 0.92250), 110, 45, "Road2");

    Vehicle vehicle8 = new Vehicle("Vehiculo8", VehicleType.CAR,
            new Coordinate(41.61880, 0.92300), 82, 40, "Road1");

    List<Vehicle> vehicles = List.of(
            vehicle1,
            vehicle2,
            vehicle3,
            vehicle4,
            vehicle5,
            vehicle6,
            vehicle7,
            vehicle8
    );
    int contador = 0 ;
    public void startSimulation() {


        for (int i = 0; i < 15; i++) {



        for (Vehicle vehicle : vehicles) {

            vehicle.move();

            if (contador> 8){
                vehicle.setSpeed((vehicle.getSpeed() * 0.20));
            }
            TrafficEvent event = vehicle.toTrafficEvent();
            ObjectMapper mapper = new ObjectMapper();
            try {
                String TrafficEventJSON = mapper.writeValueAsString(event);
                producerService.send(TrafficEventJSON);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            contador ++;

        }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
