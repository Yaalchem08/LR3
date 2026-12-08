package ru.itmo.carlson.model;

import java.util.Objects;

/** Пропеллер; исправность определяется при создании. */
public final class Propeller {
    private final boolean operational;

    public Propeller(boolean operational) {
        this.operational = operational;
    }

    public boolean isOperational() {
        return operational;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Propeller propeller)) return false;
        return operational == propeller.operational;
    }

    @Override
    public int hashCode() {
        return Objects.hash(operational);
    }

    @Override
    public String toString() {
        return "Propeller{operational=" + operational + "}";
    }
}
