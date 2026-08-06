package com.hrameeb.bigdata;

import com.hrameeb.bigdata.config.SparkConfig;
import com.hrameeb.bigdata.service.KafkaConsumerService;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.streaming.StreamingQueryException;

import java.util.concurrent.TimeoutException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SparkSession spark = SparkConfig.createSparkSession();
        spark.sparkContext().setLogLevel("ERROR");
        KafkaConsumerService consumer = new KafkaConsumerService();
        try {
            consumer.start(spark);
        } catch (StreamingQueryException e) {
            throw new RuntimeException(e);
        }

    }
}