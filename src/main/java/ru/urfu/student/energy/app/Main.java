package ru.urfu.student.energy.app;

import ru.urfu.student.energy.service.BodyStorage;
import ru.urfu.student.energy.ui.ConsoleMenu;
import ru.urfu.student.energy.ui.InputReader;

import java.io.UncheckedIOException;
import java.nio.file.Path;

public class Main {

    private static final Path DATA_FILE = Path.of("bodies.json");

    public static void main(String[] args) {
        BodyStorage storage = createStorage();
        new ConsoleMenu(storage, new InputReader(System.in)).run();
    }

    private static BodyStorage createStorage() {
        try {
            BodyStorage storage = new BodyStorage(DATA_FILE);
            System.out.println("Загружено тел из файла: " + storage.size());
            return storage;
        } catch (UncheckedIOException e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Начинаем с пустого списка, в этот раз данные сохраняться не будут");
            return new BodyStorage();
        }
    }
}
