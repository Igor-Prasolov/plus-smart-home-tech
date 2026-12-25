package ru.yandex.practicum.collector.kafka;

import lombok.RequiredArgsConstructor;
import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

@Component
@RequiredArgsConstructor
public class KafkaProd {
    private final KafkaTemplate<String, SpecificRecordBase> kafkaTemplate;
    private static final String TOPIC_HUB = "telemetry.hubs.v1";
    private static final String TOPIC_SENSOR = "telemetry.sensors.v1";

    public void sendHub(HubEventAvro hubEventAvro) {
        kafkaTemplate.send(TOPIC_HUB, hubEventAvro.getHubId(), hubEventAvro);
    }

    public void sendSensor(SensorEventAvro sensorEventAvro) {
        kafkaTemplate.send(TOPIC_SENSOR, sensorEventAvro.getHubId(), sensorEventAvro);
    }

}

