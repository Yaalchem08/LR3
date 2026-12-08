package ru.itmo.carlson.scenario;

/** Вспомогательный record с итогами выполнения сценария. */
public record SceneResult(
        boolean propellerOperational,
        boolean propellerHidden,
        int cloakCount,
        int danceSteps,
        boolean flewToCeiling,
        boolean filmingStarted
) {
    public SceneResult {
        if (cloakCount < 1 || danceSteps < 1) {
            throw new IllegalArgumentException("В сцене необходимы накидка и хотя бы один шаг танца.");
        }
        if (flewToCeiling != propellerOperational) {
            throw new IllegalArgumentException("Успех полёта должен соответствовать исправности пропеллера.");
        }
        if (filmingStarted != flewToCeiling) {
            throw new IllegalArgumentException("Съёмка начинается только после успешного полёта.");
        }
    }

    @Override
    public String toString() {
        return "накидок=" + cloakCount + ", пропеллер скрыт=" + propellerHidden
                + ", исправен=" + propellerOperational + ", шагов танца=" + danceSteps
                + ", полёт удался=" + flewToCeiling + ", камера снимает=" + filmingStarted;
    }
}
