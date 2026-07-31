package com.hrameeb.bigdata.config;

import org.apache.kafka.common.serialization.StringSerializer;
import com.hrameeb.bigdata.service.ProducerService;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class KafkaProducerConfig {
    private final static Logger logger = LoggerFactory.getLogger(ProducerService.class);

    public static Properties getProperties() {

        Properties config = new Properties();

        config.setProperty(
                ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
                "localhost:9092");

        config.setProperty(
                ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
                StringSerializer.class.getName());

        config.setProperty(
                ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
                StringSerializer.class.getName());

        return config;
    }
}

