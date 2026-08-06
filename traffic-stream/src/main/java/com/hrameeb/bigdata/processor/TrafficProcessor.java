package com.hrameeb.bigdata.processor;
import org.apache.spark.internal.config.R;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;

import org.apache.spark.sql.streaming.StreamingQueryException;

import org.apache.spark.sql.types.StructType;


import javax.xml.crypto.Data;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

import static org.apache.spark.sql.functions.*;


public  class TrafficProcessor {
    private final Map<String, Double> ultimaVelocidadMedia = new HashMap<>();
    private final Map<String, Integer> contadorCongestion = new HashMap<>();
    public void proceso (Dataset<Row> batch){

        Dataset<Row> excesoVelocidad =batch.filter(col("speed").gt(90)).select("roadId","vehicle").groupBy("roadId").count();
        excesoVelocidad.show(true);
        Dataset<Row> vehiculosDetenidos = batch.where("engineOn = false" ).groupBy("roadId").count();
        vehiculosDetenidos.show(true);

        Dataset<Row> velocidadMedia = batch.groupBy("roadId").agg(avg("speed")).alias("VelocidadMedia");
        velocidadMedia.show(false);


        List<Row> filas = velocidadMedia.collectAsList();

        for (Row fila : filas) {

            String roadId = fila.getString(0);
            double mediaActual = fila.getDouble(1);
            Double mediaAnterior = ultimaVelocidadMedia.get(roadId);

            int contador = contadorCongestion.getOrDefault(roadId, 0);

            if (mediaAnterior != null) {

                // Se inicia una posible congestión
                if (mediaAnterior - mediaActual > 15 && mediaActual < 20) {
                    contador = 1;
                }
                // La congestión continúa
                else if (contador > 0 && mediaActual < 20) {
                    contador++;
                }
                // La carretera vuelve a la normalidad
                else {
                    contador = 0;
                }

                contadorCongestion.put(roadId, contador);

                if (contador >= 5) {
                    long vehiculos = batch
                            .filter(col("roadId").equalTo(roadId))
                            .count();

                    if (vehiculos >= 5) {
                        System.out.println("ALERTA: Congestión en " + roadId);
                    }
                }
            }

            ultimaVelocidadMedia.put(roadId, mediaActual);
        }



    }


//
//    Dataset<Row> excesoVelocidad =  parsed.filter((col("speed").gt(100)));
//
//    Dataset<Row> vehiculosUnicos =  excesoVelocidad.dropDuplicates();
//
//    Dataset<Row> conteo = vehiculosUnicos.groupBy().count();
//
//        try {
//        conteo.writeStream().outputMode("complete").format("console").start().awaitTermination();
//    } catch (TimeoutException e) {
//        throw new RuntimeException(e);
//    }

}
