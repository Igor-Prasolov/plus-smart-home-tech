package ru.yandex.practicum.collector.mapping;

import org.apache.avro.specific.SpecificRecordBase;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.yandex.practicum.collector.dto.hub.HubEvent;
import ru.yandex.practicum.collector.dto.hub.device.DeviceAddedEvent;
import ru.yandex.practicum.collector.dto.hub.device.DeviceRemovedEvent;
import ru.yandex.practicum.collector.dto.hub.scenario.*;
import ru.yandex.practicum.kafka.telemetry.event.*;

@Mapper(componentModel = "spring")
public interface HubMapper {

    @Mapping(source = "deviceType", target = "type")
    DeviceAddedEventAvro toDeviceAddedEventAvro(DeviceAddedEvent deviceAddedEvent);

    DeviceRemovedEventAvro toDeviceRemovedEventAvro(DeviceRemovedEvent deviceRemovedEvent);

    ScenarioAddedEventAvro toScenarioAddedEventAvro(ScenarioAddedEvent scenarioAddedEvent);

    ScenarioRemovedEventAvro toScenarioRemovedEventAvro(ScenarioRemovedEvent scenarioRemovedEvent);

    DeviceActionAvro toDeviceActionAvro(DeviceAction deviceAction);

    default HubEventAvro toHubEventAvro(HubEvent hubEvent) {
        SpecificRecordBase payload =
                switch (hubEvent.getType()) {
                    case DEVICE_ADDED -> toDeviceAddedEventAvro((DeviceAddedEvent) hubEvent);
                    case DEVICE_REMOVED -> toDeviceRemovedEventAvro((DeviceRemovedEvent) hubEvent);
                    case SCENARIO_ADDED -> toScenarioAddedEventAvro((ScenarioAddedEvent) hubEvent);
                    case SCENARIO_REMOVED -> toScenarioRemovedEventAvro((ScenarioRemovedEvent) hubEvent);
                };

        return HubEventAvro.newBuilder()
                .setHubId(hubEvent.getHubId())
                .setTimestamp(hubEvent.getTimestamp())
                .setPayload(payload)
                .build();
    }

    default ScenarioConditionAvro toScenarioConditionAvro(ScenarioCondition scenarioCondition) {
        Object value =
                switch (scenarioCondition.getType()) {
                    // если движение или переключатель
                    case MOTION, SWITCH -> {
                        // да, нет, дефолт верни нул
                        yield switch (scenarioCondition.getValue()) {
                            case 1 -> true;
                            case 0 -> false;
                            case null -> null;
                            default -> throw new IllegalArgumentException("Invalid value");
                        };
                    }
                    default -> scenarioCondition.getValue();
                };

        return ScenarioConditionAvro.newBuilder()
                .setOperation(ConditionOperationAvro.valueOf(scenarioCondition.getOperation().name()))
                .setSensorId(scenarioCondition.getSensorId())
                .setType(ConditionTypeAvro.valueOf(scenarioCondition.getType().name()))
                .setValue(value)
                .build();
    }

}
