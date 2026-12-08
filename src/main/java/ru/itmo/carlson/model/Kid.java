package ru.itmo.carlson.model;

/** Малыш замечает маскировку и реагирует на танец. */
public final class Kid extends Person {
    public Kid(String name) {
        super(name);
    }

    public void reactToPropellerVisibility(Carlson carlson) {
        if (carlson.isPropellerVisible()) {
            System.out.println(getName() + " удивляется: пропеллер всё ещё заметен.");
        } else {
            setMood(Mood.AMUSED);
            System.out.println(getName() + " радуется: пропеллер скрылся под накидками!");
        }
    }

    @Override
    public void reactToDance(Carlson carlson) {
        setMood(Mood.AMUSED);
        System.out.println(getName() + " с интересом наблюдает за танцем.");
    }
}
