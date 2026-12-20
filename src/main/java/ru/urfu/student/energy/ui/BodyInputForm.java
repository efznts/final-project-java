package ru.urfu.student.energy.ui;

import ru.urfu.student.energy.model.Ball;
import ru.urfu.student.energy.model.Body;
import ru.urfu.student.energy.model.Car;
import ru.urfu.student.energy.model.Stone;

public class BodyInputForm {

    private static final int STONE = 1;
    private static final int CAR = 2;
    private static final int MAX_PASSENGERS = 10;

    private final InputReader input;

    public BodyInputForm(InputReader input) {
        this.input = input;
    }

    public Body readBody() {
        int type = input.readInt("Тип тела (1 - камень, 2 - машина, 3 - шар): ", STONE, CAR + 1);
        String name = input.readNonEmpty("Название: ");
        double mass = input.readDouble("Масса, кг (> 0): ", 0, false);
        double speed = input.readDouble("Скорость, м/с (>= 0): ", 0, true);

        return switch (type) {
            case STONE -> new Stone(name, mass, speed);
            case CAR -> new Car(name, mass, speed,
                    input.readInt("Пассажиров (0-" + MAX_PASSENGERS + "): ", 0, MAX_PASSENGERS));
            default -> new Ball(name, mass, speed,
                    input.readDouble("Радиус, м (> 0): ", 0, false));
        };
    }
}
