package com.example.analyticsservice.config;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;

import java.time.Duration;

@Configuration
@EnableKafkaStreams
public class AnalyticsStreamConfig {

    @Bean
    public KStream<String, String> kStream(StreamsBuilder builder) {

        KStream<String, String> ordersStream = builder.stream("orders-topic");

        ordersStream
                .mapValues(value -> {
                    double total = 0;
                    try {
                        JsonNode jsonNode = new ObjectMapper().readTree(value);
                        total = jsonNode.get("total").asDouble();
                    } catch (Exception e) { }
                    return total;
                })
                .groupByKey()
                .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                .aggregate(
                        () -> 0.0,
                        (key, newValue, aggValue) -> aggValue + newValue,
                        Materialized.with(Serdes.String(), Serdes.Double())
                )
                .toStream()
                .foreach((windowedKey, totalAmount) -> {
                    System.out.println("Window [" + windowedKey.window().startTime() +
                            " - " + windowedKey.window().endTime() + "] : total commandes = " + totalAmount);
                });

        return ordersStream;
    }

}
