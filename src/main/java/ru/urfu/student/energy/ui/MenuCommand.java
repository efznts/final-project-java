package ru.urfu.student.energy.ui;

import java.util.Optional;

public enum MenuCommand {
    SHOW_REPORT("1", "Показать отчёт"),
    ADD_BODY("2", "Добавить тело"),
    REMOVE_BODY("3", "Удалить тело"),
    CHECK_BARRIER("4", "Проверить барьер"),
    EXIT("0", "Выход");

    private final String code;
    private final String title;

    MenuCommand(String code, String title) {
        this.code = code;
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public static Optional<MenuCommand> fromCode(String code) {
        for (MenuCommand command : values()) {
            if (command.code.equals(code)) {
                return Optional.of(command);
            }
        }
        return Optional.empty();
    }
}
