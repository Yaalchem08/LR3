package ru.itmo.carlson.model;

/** Способность совершить полёт к потолку */
public interface Flyable {
    void flyToCeiling(Room room) throws FlightException;
}
