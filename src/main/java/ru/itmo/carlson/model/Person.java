package ru.itmo.carlson.model;

import java.util.Objects;

/** Общая основа для персонажей; класс Person напрямую не создаётся. */
public abstract class Person {
    private final String name;
    private Mood mood;

    protected Person(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя персонажа не может быть пустым.");
        }
        this.name = name;
        this.mood = Mood.CALM;
    }

    public final String getName() {
        return name;
    }

    public final Mood getMood() {
        return mood;
    }

    protected final void setMood(Mood mood) {
        this.mood = Objects.requireNonNull(mood, "mood");
    }

    /** Обработчик события танца. У каждого персонажа своя реакция. */
    public abstract void reactToDance(Carlson carlson);

    // Логическая идентичность персонажа — его конкретный тип и неизменяемое имя.
    // Изменяемые настроение и другие состояния специально не входят в equals/hashCode.
    @Override
    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Person person = (Person) object;
        return name.equals(person.name);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(getClass(), name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', mood=" + mood + "}";
    }
}
