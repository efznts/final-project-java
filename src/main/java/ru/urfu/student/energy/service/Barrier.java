package ru.urfu.student.energy.service;

import ru.urfu.student.energy.exception.EnergyLimitException;
import ru.urfu.student.energy.model.Body;

public class Barrier {

    public static final double DEFAULT_MAX_ENERGY = 150000;

    private final double maxEnergy;

    public Barrier(double maxEnergy) {
        if (maxEnergy <= 0) {
            throw new IllegalArgumentException("Допустимая энергия должна быть больше 0");
        }
        this.maxEnergy = maxEnergy;
    }

    public double getMaxEnergy() {
        return maxEnergy;
    }

    public void stop(Body body) {
        if (body.energy() > maxEnergy) {
            throw new EnergyLimitException(body.getName(), body.energy(), maxEnergy);
        }
    }
}
