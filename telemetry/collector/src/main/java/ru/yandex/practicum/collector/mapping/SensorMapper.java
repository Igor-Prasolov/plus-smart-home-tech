package ru.yandex.practicum.collector.mapping;

import org.apache.avro.specific.SpecificRecordBase;
import org.mapstruct.Mapper;
import ru.yandex.practicum.collector.dto.sensor.SensorEvent;
import ru.yandex.practicum.collector.dto.sensor.events.*;
import ru.yandex.practicum.kafka.telemetry.event.*;

@Mapper(componentModel = "spring")
public interface SensorMapper {

    ClimateSensorAvro toClimateSensorAvro(ClimateSensorEvent climateSensorEvent);

    LightSensorAvro toLightSensorAvro(LightSensorEvent lightSensorEvent);

    MotionSensorAvro toMotionSensorAvro(MotionSensorEvent motionSensorEvent);

    TemperatureSensorAvro toTemperatureSensorAvro(TemperatureSensorEvent temperatureSensorEvent);

    SwitchSensorAvro toSwitchSensorAvro(SwitchSensorEvent switchSensorEvent);

    default SensorEventAvro toSensorEventAvro(SensorEvent sensorEvent) {
        SpecificRecordBase payload =
                switch (sensorEvent.getType()) {
                    case LIGHT_SENSOR_EVENT -> toLightSensorAvro((LightSensorEvent) sensorEvent);
                    case CLIMATE_SENSOR_EVENT -> toClimateSensorAvro((ClimateSensorEvent) sensorEvent);
                    case MOTION_SENSOR_EVENT -> toMotionSensorAvro((MotionSensorEvent) sensorEvent);
                    case SWITCH_SENSOR_EVENT -> toSwitchSensorAvro((SwitchSensorEvent) sensorEvent);
                    case TEMPERATURE_SENSOR_EVENT -> toTemperatureSensorAvro((TemperatureSensorEvent) sensorEvent);
                };

        return SensorEventAvro.newBuilder()
                .setId(sensorEvent.getId())
                .setHubId(sensorEvent.getHubId())
                .setTimestamp(sensorEvent.getTimestamp())
                .setPayload(payload)
                .build();
    }

}
