package com.hrameeb.bigdata.config;

import org.apache.spark.sql.SparkSession;

public class SparkConfig {
    public static SparkSession createSparkSession(){
        return SparkSession.builder().
                appName("Traffic Stream").master("local[*]")
                .getOrCreate();
    }
}
