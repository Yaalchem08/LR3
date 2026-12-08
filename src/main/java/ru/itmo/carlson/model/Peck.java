package ru.itmo.carlson.model;

import java.util.Objects;

/** Пек смеётся во время танца, затем может упасть в обморок. */
public final class Peck extends Person {
    private boolean unconscious;
    private int laughterLevel;

    public Peck(String name) {
        super(name);
    }

    public boolean isUnconscious() {
        return unconscious;
    }

    public int getLaughterLevel() {
        return laughterLevel;
    }

    @Override
    public void reactToDance(Carlson carlson) {
        if (unconscious) {
            throw new IllegalStateException("Пек без сознания и не может реагировать на танец.");
        }
        laughterLevel++;
        setMood(Mood.AMUSED);
        System.out.println(getName() + " смеётся всё громче (уровень смеха " + laughterLevel + ").");
    }

    public void observeFlight(Carlson carlson) {
        Objects.requireNonNull(carlson, "carlson");
        if (!carlson.isAtCeiling()) {
            throw new IllegalStateException("Пек не увидел успешного взлёта.");
        }
        unconscious = true;
        setMood(Mood.WORRIED);
        System.out.println(getName() + " видит Карлсона под потолком и падает в обморок!");
    }

    public void recoverAndCall(CameraOperator operator) {
        Objects.requireNonNull(operator, "operator");
        if (!unconscious) {
            throw new IllegalStateException("Пек не может прийти в себя: он не терял сознание.");
        }
        unconscious = false;
        setMood(Mood.CALM);
        System.out.println(getName() + " приходит в себя и вызывает телевизионного оператора.");
        operator.receiveCall();
    }

    @Override
    public String toString() {
        return "Peck{name='" + getName() + "', mood=" + getMood()
                + ", unconscious=" + unconscious + ", laughterLevel=" + laughterLevel + "}";
    }
}
