package com.hrameeb.bigdata.service;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.hrameeb.bigdata.config.KafkaProducerConfig;
import com.hrameeb.bigdata.model.TrafficEvent;
import com.hrameeb.bigdata.model.Vehicle;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;

import java.lang.ref.SoftReference;

public class ProducerService {

    KafkaProducer<String,String> producer;
    public ProducerService() {
        producer = new KafkaProducer<>(KafkaProducerConfig.getProperties());
    }

    public void send(String event){
        ProducerRecord<String,String> record = new ProducerRecord<>("traffic-events", event);
        producer.send(record);
    };

    public void close(){
        producer.close();
    }
}
