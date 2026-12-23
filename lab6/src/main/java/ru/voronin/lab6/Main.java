package ru.voronin.lab6;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final Scanner in = new Scanner(System.in);
    private final MapCacheStore store = new MapCacheStore();

    public Main() {
    }

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        try {
            while (true) {
                System.out.println("\n1 @Invoke  2 @Default  3 @ToString  4 @Validate  5 @Two  6 @Cache  0 выход");
                switch (ask("Пункт: ")) {
                    case "1" -> System.out.println("Вызвано методов: " + Handlers.invokeAll(new Actions()));
                    case "2" -> System.out.println(Handlers.defaultName(Sample.class));
                    case "3" -> System.out.println(new User(required("Логин: "), required("Пароль: "), age()));
                    case "4" -> Handlers.validatedTypes(Sample.class)
                            .forEach(c -> System.out.println(c.getSimpleName()));
                    case "5" -> System.out.println(Handlers.twoValues(Sample.class));
                    case "6" -> cache();
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Нет такого пункта");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Ввод завершён");
        }
    }

    private void cache() {
        List<String> regions = Handlers.cacheRegions(Sample.class);
        System.out.println(regions.isEmpty() ? "Список пуст" : "Области: " + regions);
        new CacheService(store).save(Sample.class, required("Ключ: "), required("Значение: "));
        System.out.println("Кеш: " + store);
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private String required(String prompt) {
        String value = ask(prompt);
        while (value.isEmpty()) {
            System.out.println("Значение не может быть пустым");
            value = ask(prompt);
        }
        return value;
    }

    private int age() {
        while (true) {
            try {
                int age = Integer.parseInt(ask("Возраст (0-150): "));
                if (age >= 0 && age <= 150) {
                    return age;
                }
            } catch (NumberFormatException e) {
                System.out.println("Нужно целое число");
                continue;
            }
            System.out.println("Возраст вне диапазона");
        }
    }
}
