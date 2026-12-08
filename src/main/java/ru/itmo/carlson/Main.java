package ru.itmo.carlson;

import ru.itmo.carlson.scenario.SceneResult;
import ru.itmo.carlson.scenario.SceneScenario;

import java.util.Random;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        long seed = new Random().nextLong();
        boolean errorDemo = false;
        boolean specifiedSeed = false;

        for (int i = 0; i < args.length; i++) {
            if ("--seed".equals(args[i])) {
                if (specifiedSeed || i + 1 >= args.length) {
                    printUsage();
                    return;
                }
                try {
                    seed = Long.parseLong(args[++i]);
                    specifiedSeed = true;
                } catch (NumberFormatException exception) {
                    System.err.println("Зерно генератора должно быть целым числом типа long.");
                    return;
                }
            } else if ("--demo-errors".equals(args[i])) {
                errorDemo = true;
            } else {
                printUsage();
                return;
            }
        }

        System.out.println("Лабораторная работа № 3. Вариант 666: Карлсон");
        System.out.println("Зерно случайных чисел: " + seed);
        SceneResult result = new SceneScenario(new Random(seed), errorDemo).run();
        System.out.println("\nИтоги сцены: " + result);
    }

    private static void printUsage() {
        System.err.println("Запуск: java ru.itmo.carlson.Main [--seed ЧИСЛО] [--demo-errors]");
    }
}
