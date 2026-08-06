package com.hrameeb.bigdata.service;

import com.hrameeb.bigdata.processor.TrafficProcessor;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.functions;
import org.apache.spark.sql.streaming.StreamingQueryException;
import org.apache.spark.sql.types.DataTypes;
import org.apache.spark.sql.types.StructType;

import java.util.concurrent.TimeoutException;

import static org.apache.spark.sql.functions.*;

public class KafkaConsumerService {
    TrafficProcessor trafficProcessor = new TrafficProcessor();
    public Dataset<Row> readTrafficEvents(SparkSession sparkSession){

        return sparkSession.readStream().format("kafka").option("kafka.bootstrap.servers", "localhost:9092")
                .option("subscribe", "traffic-events").option("startingOffsets","latest").load();
    }
    StructType schema = new StructType().add("vehicle", DataTypes.StringType)
            .add("speed", DataTypes.DoubleType)
            .add("heading", DataTypes.DoubleType)
            .add("timestamp", DataTypes.TimestampType)
            .add("engineOn", DataTypes.BooleanType)
            .add("roadId", DataTypes.StringType)
            .add(
                    "coordinate",
                    new StructType()
                            .add("latitude", DataTypes.DoubleType)
                            .add("longitude", DataTypes.DoubleType)
            );

    public void start(SparkSession spark) throws StreamingQueryException{

        Dataset<Row> stream = readTrafficEvents(spark);
        Dataset<Row> json = stream.selectExpr("CAST(value AS STRING) as json");

        Dataset<Row> trafficEvents = json.select(
                from_json(
                        col("json"),
                        schema
                ).alias("event")
        );
        Dataset<Row> parsed = trafficEvents.select("event.*");
        try {
            parsed.writeStream().foreachBatch((batch,batchId) -> {
                if(batch.isEmpty()){
                    return;
                }

               trafficProcessor.proceso(batch);
            }).start().awaitTermination();
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        }


    }

}
