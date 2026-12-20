package ru.urfu.student.energy.model;

public class Ball extends Body {

    private static final double ROTATION_FACTOR = 0.7;

    private final double radius;

    public Ball(String name, double mass, double speed, double radius) {
        super(name, mass, speed);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше 0");
        }
        this.radius = radius;
    }

    public double energy() {
        return ROTATION_FACTOR * getMass() * getSpeed() * getSpeed();
    }

    public String getType() {
        return "Ball";
    }

    public String getExtra() {
        return String.valueOf(radius);
    }

    public String toString() {
        return "Шар " + super.toString() + ", радиус=" + radius + " м";
    }
}
