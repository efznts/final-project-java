package ru.urfu.student.energy.ui;

import ru.urfu.student.energy.model.EnergyLevel;
import ru.urfu.student.energy.model.Measurement;
import ru.urfu.student.energy.service.EnergyReport;

import java.util.List;
import java.util.Map;

public class ReportPrinter {

    public void printMeasurements(List<Measurement> measurements) {
        for (Measurement measurement : measurements) {
            System.out.println(formatLine(measurement));
        }
    }

    public void printCounts(Map<EnergyLevel, Integer> counts) {
        System.out.println();
        for (EnergyLevel level : EnergyLevel.values()) {
            System.out.println("Уровень " + level.getTitle() + ": " + counts.get(level));
        }
    }

    public void printLines(List<String> lines) {
        for (String line : lines) {
            System.out.println(line);
        }
    }

    private String formatLine(Measurement measurement) {
        return measurement.name() + ": E = " + measurement.energy() + " Дж, уровень "
                + measurement.level().getTitle() + " - " + EnergyReport.advice(measurement.level());
    }
}
