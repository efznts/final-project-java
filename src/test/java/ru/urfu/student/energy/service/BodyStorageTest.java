package ru.urfu.student.energy.service;

import org.junit.jupiter.api.Test;
import ru.urfu.student.energy.exception.BodyNotFoundException;
import ru.urfu.student.energy.exception.EnergyLimitException;
import ru.urfu.student.energy.model.Car;
import ru.urfu.student.energy.model.Stone;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BodyStorageTest {

    @Test
    public void testAddFindRemove() throws BodyNotFoundException {
        BodyStorage storage = new BodyStorage();
        storage.add(new Stone("Камень", 2, 10));
        assertEquals("Камень", storage.findByName("Камень").getName());
        storage.remove("Камень");
        assertEquals(0, storage.size());
    }

    @Test
    public void testNotFound() {
        BodyStorage storage = new BodyStorage();
        BodyNotFoundException e = assertThrows(BodyNotFoundException.class,
                () -> storage.findByName("Трактор"));
        assertEquals("Тело с названием \"Трактор\" не найдено", e.getMessage());
    }

    @Test
    public void testDuplicateName() {
        BodyStorage storage = new BodyStorage();
        storage.add(new Stone("Камень", 2, 10));
        assertThrows(IllegalArgumentException.class, () -> storage.add(new Stone("Камень", 3, 5)));
    }

    @Test
    public void testBarrier() {
        Barrier barrier = new Barrier(150000);
        assertThrows(EnergyLimitException.class, () -> barrier.stop(new Car("Лада", 1000, 20, 2)));

        List<String> messages = EnergyReport.checkBarrier(barrier,
                List.of(new Car("Лада", 1000, 20, 2), new Stone("Камень", 2, 10)));
        assertEquals(2, messages.size());
        assertEquals("Барьер остановил: Камень", messages.get(1));
    }
}
