package ru.voronin.lab6;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Меню, демонстрирующее все аннотации. */
public class Main {
    /** Ввод с консоли. */
    private final Scanner in = new Scanner(System.in);
    /** Кеш меню. */
    private final MapCacheStore store = new MapCacheStore();

    /** Создаёт меню. */
    public Main() {
    }

    /**
     * Точка входа.
     *
     * @param args не используются
     */
    public static void main(String[] args) {
        new Main().run();
    }

    /** Основной цикл меню. */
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

    /**
     * Показывает работу @Cache.
     *
     * @throws NoSuchElementException если ввод закончился
     */
    private void cache() {
        List<String> regions = Handlers.cacheRegions(Sample.class);
        System.out.println(regions.isEmpty() ? "Список пуст" : "Области: " + regions);
        new CacheService(store).save(Sample.class, required("Ключ: "), required("Значение: "));
        System.out.println("Кеш: " + store);
    }

    /**
     * Выводит приглашение и читает строку.
     *
     * @param prompt приглашение
     * @return введённая строка
     * @throws java.util.NoSuchElementException если ввод закончился
     */
    private String ask(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    /**
     * Читает непустую строку.
     *
     * @param prompt приглашение
     * @return непустая строка
     * @throws java.util.NoSuchElementException если ввод закончился
     */
    private String required(String prompt) {
        String value = ask(prompt);
        while (value.isEmpty()) {
            System.out.println("Значение не может быть пустым");
            value = ask(prompt);
        }
        return value;
    }

    /**
     * Читает возраст.
     *
     * @return число от 0 до 150
     * @throws java.util.NoSuchElementException если ввод закончился
     */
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
