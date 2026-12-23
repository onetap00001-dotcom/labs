package ru.voronin.lab5;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class Main {
    private final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        while (true) {
            System.out.println("""

                    1 - Дробь с кэшем     2 - Счётчик мяуканий
                    3 - Списки (3.9)      4 - Абитуриенты (4.4)
                    5 - Звонкие (5.5)     6 - Очередь (6.1)
                    7 - Ломаная (7.1)     8 - Номера (7.2)
                    0 - Выход""");
            try {
                switch (ask("Задание: ")) {
                    case "1" -> fraction();
                    case "2" -> cat();
                    case "3" -> lists();
                    case "4" -> {
                        List<String> failed = new Admission(file("applicants.txt")).failed();
                        System.out.println(failed.isEmpty() ? "Все допущены" : "Не допущены:");
                        failed.forEach(System.out::println);
                    }
                    case "5" -> System.out.println(new VoicedLetters(file("text.txt")).find());
                    case "6" -> {
                        ReverseQueue<String> q = new ReverseQueue<>(words("Элементы очереди через пробел: "));
                        System.out.println(q + "\nВ обратном порядке: " + q.reversed());
                    }
                    case "7" -> polyline();
                    case "8" -> System.out.println(new PhoneBook(file("people.txt")).group());
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Нет такого пункта");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: ожидалось целое число");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Не удалось прочитать файл: " + e.getMessage());
            } catch (NoSuchElementException e) {
                return;
            }
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private int number(String prompt) {
        return Integer.parseInt(ask(prompt));
    }

    private List<String> words(String prompt) {
        String line = ask(prompt);
        return line.isEmpty() ? List.of() : List.of(line.split("\\s+"));
    }

    private Path file(String byDefault) {
        String name = ask("Файл (Enter - " + byDefault + "): ");
        return Path.of(name.isEmpty() ? byDefault : name);
    }

    private void fraction() {
        CachedFraction f = new CachedFraction(number("Числитель: "), number("Знаменатель: "));
        System.out.println(f + " = " + f.value());
        System.out.println("Повторно: " + f.value());
        f.setNumerator(number("Новый числитель: "));
        System.out.println(f + " = " + f.value());
        f.setDenominator(number("Новый знаменатель: "));
        System.out.println(f + " = " + f.value());
    }

    private void cat() {
        Cat cat = new Cat(ask("Имя кота: "));
        cat.meow();
        cat.meow(3);
        MeowCounter counter = new MeowCounter(cat);
        Funs.meowsCare(counter);
        System.out.println("кот мяукал " + counter.getCount() + " раз");
    }

    private void lists() {
        SymmetricDifference<String> d = new SymmetricDifference<>(
                words("L1 через пробел: "), words("L2 через пробел: "));
        System.out.println(d + "\nL=" + d.build());
    }

    private void polyline() {
        int n = number("Сколько точек: ");
        if (n < 1 || n > 1000) throw new IllegalArgumentException("Нужно от 1 до 1000");
        List<Point> points = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<String> p = words("x y: ");
            if (p.size() != 2) throw new IllegalArgumentException("Нужно два числа");
            points.add(new Point(Integer.parseInt(p.get(0)), Integer.parseInt(p.get(1))));
        }
        System.out.println(Polyline.fromPoints(points));
    }

    @Override
    public String toString() {
        return "Меню лабораторной №5";
    }
}
