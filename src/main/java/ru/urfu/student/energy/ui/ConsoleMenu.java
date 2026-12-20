package ru.urfu.student.energy.ui;

import ru.urfu.student.energy.exception.BodyNotFoundException;
import ru.urfu.student.energy.model.Measurement;
import ru.urfu.student.energy.service.Barrier;
import ru.urfu.student.energy.service.BodyStorage;
import ru.urfu.student.energy.service.EnergyReport;

import java.util.List;

public class ConsoleMenu {

    private final BodyStorage storage;
    private final InputReader input;
    private final BodyInputForm form;
    private final ReportPrinter printer = new ReportPrinter();

    public ConsoleMenu(BodyStorage storage, InputReader input) {
        this.storage = storage;
        this.input = input;
        this.form = new BodyInputForm(input);
    }

    public void run() {
        MenuCommand command;
        do {
            printMenu();
            command = readCommand();
            execute(command);
        } while (command != MenuCommand.EXIT);
    }

    private void printMenu() {
        System.out.println();
        for (MenuCommand command : MenuCommand.values()) {
            System.out.println(command.getCode() + " - " + command.getTitle());
        }
    }

    private MenuCommand readCommand() {
        while (true) {
            String code = input.readLine("Выберите пункт: ");
            var command = MenuCommand.fromCode(code);
            if (command.isPresent()) {
                return command.get();
            }
            System.out.println("Нет такого пункта, попробуйте ещё раз");
        }
    }

    private void execute(MenuCommand command) {
        switch (command) {
            case SHOW_REPORT -> showReport();
            case ADD_BODY -> addBody();
            case REMOVE_BODY -> removeBody();
            case CHECK_BARRIER -> checkBarrier();
            case EXIT -> System.out.println("Программа завершена");
        }
    }

    private void showReport() {
        if (storage.size() == 0) {
            System.out.println("Список пуст");
            return;
        }
        List<Measurement> measurements = EnergyReport.measureAll(storage.getAll());
        printer.printMeasurements(measurements);
        printer.printCounts(EnergyReport.countByLevel(measurements));
    }

    private void addBody() {
        try {
            storage.add(form.readBody());
            System.out.println("Добавлено и сохранено в файл");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void removeBody() {
        String name = input.readNonEmpty("Введите название тела: ");
        try {
            storage.remove(name);
            System.out.println("Удалено и сохранено в файл");
        } catch (BodyNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void checkBarrier() {
        Barrier barrier = new Barrier(Barrier.DEFAULT_MAX_ENERGY);
        System.out.println("Допустимая энергия барьера: " + barrier.getMaxEnergy() + " Дж");
        printer.printLines(EnergyReport.checkBarrier(barrier, storage.getAll()));
    }
}
