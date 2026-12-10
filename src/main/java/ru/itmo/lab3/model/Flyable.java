package ru.itmo.lab3.model;

/** Способность совершить полёт к потолку */
public interface Flyable {
    void flyToCeiling(Room room) throws FlightException;
}
