package com.hrameeb.bigdata;

import com.hrameeb.bigdata.service.ProducerService;
import com.hrameeb.bigdata.simulator.TrafficSimulator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        ProducerService producer = new ProducerService();

        TrafficSimulator simulator = new TrafficSimulator(producer);

        simulator.startSimulation();

        producer.close();
    }
}