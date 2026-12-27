package ru.yandex.practicum.collector.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.collector.dto.hub.HubEvent;
import ru.yandex.practicum.collector.dto.sensor.SensorEvent;
import ru.yandex.practicum.collector.kafka.KafkaProd;
import ru.yandex.practicum.collector.mapping.HubMapper;
import ru.yandex.practicum.collector.mapping.SensorMapper;

@Service
@RequiredArgsConstructor
public class CollectorServiceImpl implements CollectorService {
    private final HubMapper hubMapper;
    private final SensorMapper sensorMapper;
    private final KafkaProd kafkaProd;

    @Override
    public void createEventSensor(SensorEvent sensorEvent) {
        kafkaProd.sendSensor(sensorMapper.toSensorEventAvro(sensorEvent));
    }

    @Override
    public void createEventHub(HubEvent hubEvent) {
        kafkaProd.sendHub(hubMapper.toHubEventAvro(hubEvent));
    }
}
