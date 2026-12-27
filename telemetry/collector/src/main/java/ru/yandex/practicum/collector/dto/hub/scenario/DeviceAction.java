package ru.yandex.practicum.collector.dto.hub.scenario;

import lombok.Data;

@Data
public class DeviceAction {
    private String sensorId;
    private ActionType type;
    private Integer value;

}


