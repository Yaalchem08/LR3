package ru.itmo.carlson.scenario;

import ru.itmo.carlson.model.*;

import java.util.Objects;
import java.util.Random;

/** Управляет последовательностью событий, не смешивая её с моделями объектов. */
public final class SceneScenario {
    private final Random random;
    private final boolean demonstrateUncheckedException;

    public SceneScenario(Random random, boolean demonstrateUncheckedException) {
        this.random = Objects.requireNonNull(random, "random");
        this.demonstrateUncheckedException = demonstrateUncheckedException;
    }

    public SceneResult run() {
        Room room = new Room("Гостиная");
        Propeller propeller = new Propeller(random.nextBoolean());
        Carlson carlson = new Carlson("Карлсон", propeller);
        Kid kid = new Kid("Малыш");
        Peck peck = new Peck("Пек");

        // Эти три персонажа обязательно присутствуют с начала сцены.
        room.addPerson(carlson);
        room.addPerson(kid);
        room.addPerson(peck);
        System.out.println("\nВ комнате: " + carlson.getName() + ", " + kid.getName()
                + " и господин " + peck.getName() + ".");

        int cloakCount = 2 + random.nextInt(3);
        for (int i = 1; i <= cloakCount; i++) {
            boolean coversPropeller = random.nextBoolean();
            carlson.putOnCloak(new Cloak("Накидка № " + i, coversPropeller));
        }
        kid.reactToPropellerVisibility(carlson);

        int danceSteps = 1 + random.nextInt(4);
        System.out.println("\nКарлсон начинает танцевать.");
        for (int i = 0; i < danceSteps; i++) {
            carlson.performDanceStep();
            // Observer: все персонажи в Room получают событие танца.
            room.announceDance(carlson);
        }

        CameraOperator operator = new CameraOperator("Телевизионный оператор");
        TelevisionCamera camera = new TelevisionCamera("Телекамера");
        if (demonstrateUncheckedException) {
            try {
                operator.startFilming(camera);
            } catch (IllegalStateException exception) {
                System.out.println("[Демонстрация unchecked-исключения] " + exception.getMessage());
            }
        }

        // Попытка полёта ОБЯЗАТЕЛЬНА: случайная возможность попытки убрана.
        System.out.println("\nКарлсон пытается подняться к потолку.");
        Flyable flyer = carlson;
        try {
            flyer.flyToCeiling(room);
            peck.observeFlight(carlson);
            peck.recoverAndCall(operator);
            room.addPerson(operator); // Оператор появляется только после вызова.
            operator.startFilming(camera);
        } catch (FlightException exception) {
            // Проверяемое исключение: Карлсон остаётся на полу, Пек не падает в обморок.
            System.out.println(exception.getMessage());
            System.out.println("Карлсон остаётся на полу. Оператора не вызывают.");
        }

        return new SceneResult(propeller.isOperational(), !carlson.isPropellerVisible(),
                cloakCount, danceSteps, carlson.isAtCeiling(), camera.isRecording());
    }
}
