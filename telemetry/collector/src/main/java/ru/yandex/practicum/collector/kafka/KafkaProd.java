package ru.yandex.practicum.collector.kafka;

import jakarta.annotation.PreDestroy;
import org.apache.avro.specific.SpecificRecordBase;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.kafka.serialization.AvroSerializer;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

import java.util.Properties;

@Component
public class KafkaProd {
    private static final String TOPIC_HUB = "telemetry.hubs.v1";
    private static final String TOPIC_SENSOR = "telemetry.sensors.v1";
    private static final String HOST = "localhost:9092";
    private final KafkaProducer<String, SpecificRecordBase> producer;

    public KafkaProd() {
        Properties config = new Properties();
        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, HOST);
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, AvroSerializer.class);
        this.producer = new KafkaProducer<>(config);
    }

    public void sendHub(HubEventAvro hubEventAvro) {
        ProducerRecord<String, SpecificRecordBase> record
                = new ProducerRecord<>(TOPIC_HUB, hubEventAvro.getHubId(), hubEventAvro);

        producer.send(record);
    }


    public void sendSensor(SensorEventAvro sensorEventAvro) {
        ProducerRecord<String, SpecificRecordBase> record
                = new ProducerRecord<>(TOPIC_SENSOR, sensorEventAvro.getHubId(), sensorEventAvro);

        producer.send(record);
    }

    @PreDestroy
    public void close() {
        producer.close();
    }

}

