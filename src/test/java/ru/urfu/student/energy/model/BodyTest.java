package ru.urfu.student.energy.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BodyTest {

    @Test
    public void testEnergyOfEachBody() {
        assertEquals(100, new Stone("Камень", 2, 10).energy(), 0.0001);
        assertEquals(228000, new Car("Лада", 1000, 20, 2).energy(), 0.0001);
        assertEquals(5.6, new Ball("Мяч", 0.5, 4, 0.1).energy(), 0.0001);
    }

    @Test
    public void testCompareAndSort() {
        Body[] bodies = {
                new Car("Лада", 1000, 20, 2),
                new Stone("Камень", 2, 10),
                new Ball("Мяч", 0.5, 4, 0.1)
        };
        Arrays.sort(bodies);
        assertEquals("Мяч", bodies[0].getName());
        assertEquals("Лада", bodies[2].getName());
        assertTrue(bodies[0].compareTo(bodies[1]) < 0);
    }

    @Test
    public void testLevel() {
        assertEquals(EnergyLevel.LOW, new Stone("Камень", 2, 10).getLevel());
        assertEquals(EnergyLevel.HIGH, new Car("Лада", 1000, 20, 2).getLevel());
    }

    @Test
    public void testWrongData() {
        assertThrows(IllegalArgumentException.class, () -> new Stone("Камень", -1, 10));
        assertThrows(IllegalArgumentException.class, () -> new Stone("", 2, 10));
        assertThrows(IllegalArgumentException.class, () -> new Car("Лада", 1000, 20, -1));
    }

    @Test
    public void testMeasurementRecord() {
        Measurement a = new Measurement("Камень", 100, EnergyLevel.LOW);
        Measurement b = new Measurement("Камень", 100, EnergyLevel.LOW);
        assertEquals(a, b);
        assertThrows(IllegalArgumentException.class, () -> new Measurement("А", -1, EnergyLevel.LOW));
    }
}
