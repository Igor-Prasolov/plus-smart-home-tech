package ru.yandex.practicum.collector.service;

import ru.yandex.practicum.collector.dto.hub.HubEvent;
import ru.yandex.practicum.collector.dto.sensor.SensorEvent;

public interface CollectorService {

    void createEventSensor(SensorEvent sensorEvent);

    void createEventHub(HubEvent hubEvent);
}
