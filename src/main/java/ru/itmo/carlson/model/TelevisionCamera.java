package ru.itmo.carlson.model;

import java.util.Objects;

/** Телевизионная камера имеет состояние записи. */
public final class TelevisionCamera {
    private final String name;
    private boolean recording;

    public TelevisionCamera(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название камеры не может быть пустым.");
        }
        this.name = name;
    }

    public boolean isRecording() {
        return recording;
    }

    public void startRecording() {
        if (recording) {
            throw new IllegalStateException("Камера уже записывает.");
        }
        recording = true;
        System.out.println("Камера «" + name + "» включена: запись идёт.");
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof TelevisionCamera camera)) return false;
        return name.equals(camera.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "TelevisionCamera{name='" + name + "', recording=" + recording + "}";
    }
}
