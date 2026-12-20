package ru.urfu.student.energy.model;

public class Car extends Body {

    private static final double PASSENGER_MASS = 70;

    private final int passengers;

    public Car(String name, double mass, double speed, int passengers) {
        super(name, mass, speed);
        if (passengers < 0) {
            throw new IllegalArgumentException("Пассажиров не может быть меньше 0");
        }
        this.passengers = passengers;
    }

    public double energy() {
        double totalMass = getMass() + passengers * PASSENGER_MASS;
        return totalMass * getSpeed() * getSpeed() / 2;
    }

    public String getType() {
        return "Car";
    }

    public String getExtra() {
        return String.valueOf(passengers);
    }

    public String toString() {
        return "Машина " + super.toString() + ", пассажиров=" + passengers;
    }
}
