package ru.itmo.carlson.model;

import java.util.Objects;

/** Накидка, чей булев вклад участвует в совместной маскировке пропеллера. */
public final class Cloak {
    private final String name;
    private final boolean coversPropeller;

    public Cloak(String name, boolean coversPropeller) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название накидки не может быть пустым.");
        }
        this.name = name;
        this.coversPropeller = coversPropeller;
    }

    public String getName() {
        return name;
    }

    public boolean coversPropeller() {
        return coversPropeller;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Cloak cloak)) return false;
        return coversPropeller == cloak.coversPropeller && name.equals(cloak.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, coversPropeller);
    }

    @Override
    public String toString() {
        return "Cloak{name='" + name + "', coversPropeller=" + coversPropeller + "}";
    }
}
