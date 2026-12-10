package ru.itmo.lab3.model;

/** Собственное проверяемое исключение неудачного полёта. */
public class FlightException extends Exception {
    private static final long serialVersionUID = 1L;

    public FlightException(String reason) {
        super(reason);
    }

    @Override
    public String getMessage() {
        return "Полёт не состоялся: " + super.getMessage();
    }
}
