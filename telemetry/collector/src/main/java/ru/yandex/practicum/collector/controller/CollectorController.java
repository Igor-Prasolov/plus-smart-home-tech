package ru.yandex.practicum.collector.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.collector.dto.hub.HubEvent;
import ru.yandex.practicum.collector.dto.sensor.SensorEvent;
import ru.yandex.practicum.collector.service.CollectorService;

@RestController
@RequestMapping("/events")
@Slf4j
@RequiredArgsConstructor
@Validated
public class CollectorController {
    private final CollectorService collectorService;

    @PostMapping("/sensors")
    public void createEventSensor(@Valid @RequestBody SensorEvent sensorEvent) {
        log.info("Call createEvSen from controller");
        collectorService.createEventSensor(sensorEvent);
    }

    @PostMapping("/hubs")
    public void createEventHub(@Valid @RequestBody HubEvent hubEvent) {
        log.info("Call createEvHub from controller");
        collectorService.createEventHub(hubEvent);
    }


}
