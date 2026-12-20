package ru.urfu.student.energy.service;

import ru.urfu.student.energy.exception.BodyNotFoundException;
import ru.urfu.student.energy.model.Body;
import ru.urfu.student.energy.repository.JsonBodyRepository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BodyStorage {

    private final List<Body> bodies = new ArrayList<>();
    private final Path file;

    public BodyStorage() {
        this.file = null;
    }

    public BodyStorage(Path file) {
        this.file = file;
        try {
            bodies.addAll(JsonBodyRepository.load(file));
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать файл " + file, e);
        }
    }

    public void add(Body body) {
        if (contains(body.getName())) {
            throw new IllegalArgumentException("Тело с названием \"" + body.getName() + "\" уже есть");
        }
        bodies.add(body);
        save();
    }

    public void remove(String name) throws BodyNotFoundException {
        bodies.remove(findByName(name));
        save();
    }

    public Body findByName(String name) throws BodyNotFoundException {
        for (Body body : bodies) {
            if (body.getName().equals(name)) {
                return body;
            }
        }
        throw new BodyNotFoundException(name);
    }

    public boolean contains(String name) {
        for (Body body : bodies) {
            if (body.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public List<Body> getAll() {
        return List.copyOf(bodies);
    }

    public int size() {
        return bodies.size();
    }

    private void save() {
        if (file == null) {
            return;
        }
        try {
            JsonBodyRepository.save(file, bodies);
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось сохранить данные в файл " + file, e);
        }
    }
}
