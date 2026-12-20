package ru.urfu.student.energy.service;

import ru.urfu.student.energy.exception.EnergyLimitException;
import ru.urfu.student.energy.model.Body;
import ru.urfu.student.energy.model.EnergyLevel;
import ru.urfu.student.energy.model.Measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EnergyReport {

    private EnergyReport() {
    }

    public static Measurement measure(Body body) {
        return new Measurement(body.getName(), body.energy(), body.getLevel());
    }

    public static List<Measurement> measureAll(List<Body> bodies) {
        List<Measurement> result = new ArrayList<>();
        for (Body body : bodies) {
            result.add(measure(body));
        }
        Collections.sort(result);
        return result;
    }

    public static Map<EnergyLevel, Integer> countByLevel(List<Measurement> measurements) {
        Map<EnergyLevel, Integer> counts = new EnumMap<>(EnergyLevel.class);
        for (EnergyLevel level : EnergyLevel.values()) {
            counts.put(level, 0);
        }
        for (Measurement measurement : measurements) {
            counts.merge(measurement.level(), 1, Integer::sum);
        }
        return counts;
    }

    public static String advice(EnergyLevel level) {
        return switch (level) {
            case LOW -> "Безопасно";
            case MEDIUM -> "Нужна осторожность";
            case HIGH -> "Опасно, нужна защита";
        };
    }

    public static List<String> checkBarrier(Barrier barrier, List<Body> bodies) {
        List<String> messages = new ArrayList<>();
        for (Body body : bodies) {
            try {
                barrier.stop(body);
                messages.add("Барьер остановил: " + body.getName());
            } catch (EnergyLimitException e) {
                messages.add("Ошибка: " + e.getMessage());
            }
        }
        return messages;
    }
}
