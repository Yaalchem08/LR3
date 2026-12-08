package ru.itmo.carlson.model;

import java.util.Objects;

/** Телевизионный оператор приходит по вызову Пека. */
public final class CameraOperator extends Person {
    private boolean called;

    public CameraOperator(String name) {
        super(name);
    }

    public void receiveCall() {
        called = true;
        System.out.println(getName() + " получает вызов.");
    }

    public boolean isCalled() {
        return called;
    }

    public void startFilming(TelevisionCamera camera) {
        Objects.requireNonNull(camera, "camera");
        if (!called) {
            throw new IllegalStateException("Оператор ещё не был вызван Пеком.");
        }
        camera.startRecording();
        System.out.println(getName() + " начинает снимать Карлсона.");
    }

    @Override
    public void reactToDance(Carlson carlson) {
        setMood(Mood.AMUSED);
        System.out.println(getName() + " наблюдает за танцем через камеру.");
    }

    @Override
    public String toString() {
        return "CameraOperator{name='" + getName() + "', mood=" + getMood()
                + ", called=" + called + "}";
    }
}
