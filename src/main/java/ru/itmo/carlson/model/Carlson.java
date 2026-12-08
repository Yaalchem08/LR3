package ru.itmo.carlson.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Карлсон: надевает накидки, танцует и пытается взлететь. */
public final class Carlson extends Person implements Flyable {
    private final Propeller propeller;
    private final ArrayList<Cloak> wornCloaks = new ArrayList<>();
    private boolean atCeiling;

    public Carlson(String name, Propeller propeller) {
        super(name);
        this.propeller = Objects.requireNonNull(propeller, "propeller");
    }

    public Propeller getPropeller() {
        return propeller;
    }

    public List<Cloak> getWornCloaks() {
        return List.copyOf(wornCloaks);
    }

    public boolean isAtCeiling() {
        return atCeiling;
    }

    /** A group needs multiple cloaks and a strict majority contributing coverage. */
    public boolean isPropellerVisible() {
        if (wornCloaks.size() < 2) {
            return true;
        }
        long coveringCloaks = wornCloaks.stream().filter(Cloak::coversPropeller).count();
        return coveringCloaks * 2 <= wornCloaks.size();
    }

    public void putOnCloak(Cloak cloak) {
        wornCloaks.add(Objects.requireNonNull(cloak, "cloak"));
        System.out.println(getName() + " надевает накидку «" + cloak.getName() + "».");
    }

    public void performDanceStep() {
        if (propeller.isOperational()) {
            System.out.println(getName() + " танцует и пролетает мимо Пека.");
        } else {
            System.out.println(getName() + " танцует и проходит мимо Пека: пропеллер пока не работает.");
        }
    }

    @Override
    public void reactToDance(Carlson carlson) {
        setMood(Mood.AMUSED);
        System.out.println(getName() + " хихикает и подмигивает Пеку.");
    }

    @Override
    public void flyToCeiling(Room room) throws FlightException {
        Objects.requireNonNull(room, "room");
        if (!room.contains(this)) {
            throw new IllegalStateException("Карлсон не находится в указанной комнате.");
        }
        if (atCeiling) {
            throw new IllegalStateException("Карлсон уже находится у потолка.");
        }
        if (!propeller.isOperational()) {
            throw new FlightException("пропеллер неисправен");
        }
        atCeiling = true;
        System.out.println(getName() + " взлетает к потолку!");
    }

    @Override
    public String toString() {
        return "Carlson{name='" + getName() + "', mood=" + getMood()
                + ", cloakCount=" + wornCloaks.size() + ", atCeiling=" + atCeiling + "}";
    }
}
