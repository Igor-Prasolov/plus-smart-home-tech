package ru.yandex.practicum.collector.dto.sensor.events;

import lombok.Getter;
import lombok.Setter;
import ru.yandex.practicum.collector.dto.sensor.SensorEvent;
import ru.yandex.practicum.collector.dto.sensor.SensorEventType;

@Getter
@Setter
public class LightSensorEvent extends SensorEvent {


    private int linkQuality;
    private int luminosity;

    @Override
    public SensorEventType getType() {
        return SensorEventType.LIGHT_SENSOR_EVENT;
    }
}
