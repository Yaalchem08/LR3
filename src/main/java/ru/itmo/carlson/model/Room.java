package ru.itmo.carlson.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Комната хранит присутствующих и уведомляет их о танце (Observer). */
public final class Room {
    private final String name;
    private final ArrayList<Person> people = new ArrayList<>();

    public Room(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название комнаты не может быть пустым.");
        }
        this.name = name;
    }

    public void addPerson(Person person) {
        Objects.requireNonNull(person, "person");
        if (people.contains(person)) {
            throw new IllegalStateException("Персонаж уже находится в комнате: " + person.getName());
        }
        people.add(person);
    }

    public boolean contains(Person person) {
        return people.contains(person);
    }

    public List<Person> getPeople() {
        return List.copyOf(people);
    }

    /** Уведомить всех подписанных персонажей о событии танца. */
    public void announceDance(Carlson carlson) {
        if (!people.contains(carlson)) {
            throw new IllegalStateException("Карлсон отсутствует в комнате.");
        }
        for (Person person : people) {
            person.reactToDance(carlson);
        }
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Room room)) return false;
        return name.equals(room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Room{name='" + name + "', people=" + people + "}";
    }
}
