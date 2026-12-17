package ru.voronin.main;

import ru.voronin.geography.City;
import ru.voronin.geography.Route;
import ru.voronin.geography.TwoWayCity;
import ru.voronin.geometry.Point;
import ru.voronin.math.Fraction;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Точка входа (задание 7.2). Единственный класс с main во всём проекте.
 */
public class Main {
    private static final Map<String, City> CITIES = new LinkedHashMap<>();

    public static void main(String[] args) {
        handleCommandLine(args);
        buildDemoMap();

        boolean running = true;
        while (running) {
            System.out.println("\n===== Лабораторная №3, вариант 2 =====");
            System.out.println("1. Дроби (1.4, 3.1, 4.2)");
            System.out.println("2. Сложение чисел (5.1)");
            System.out.println("3. Города и дороги (1.10)");
            System.out.println("4. Маршрут (2.5)");
            System.out.println("5. Сравнение городов (6.5)");
            System.out.println("6. Возведение в степень (7.3)");
            System.out.println("7. Клонирование точки (8.4)");
            System.out.println("0. Выход");
            switch (ConsoleInput.readInt("Ваш выбор: ", 0, 7)) {
                case 1: fractionsDemo(); break;
                case 2: sumDemo(); break;
                case 3: citiesMenu(); break;
                case 4: routeDemo(); break;
                case 5: equalsDemo(); break;
                case 6: powerDemo(); break;
                case 7: cloneDemo(); break;
                default: running = false;
            }
        }
        System.out.println("До свидания!");
    }

    // ---------- 7.3: параметры командной строки ----------
    private static void handleCommandLine(String[] args) {
        if (args.length == 0) {
            return;
        }
        if (args.length != 2) {
            System.out.println("Для возведения в степень нужно ровно 2 аргумента: X и Y.");
            return;
        }
        printPower(args[0], args[1]);
    }

    private static void printPower(String x, String y) {
        try {
            System.out.println(x + " ^ " + y + " = " + PowerCalculator.power(x, y));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: X и Y должны быть целыми числами (" + e.getMessage() + ")");
        }
    }

    private static void powerDemo() {
        System.out.println("\n--- Возведение в степень ---");
        String x = ConsoleInput.readNonEmpty("X: ");
        String y = ConsoleInput.readNonEmpty("Y: ");
        printPower(x, y);
    }

    // ---------- дроби ----------
    private static void fractionsDemo() {
        System.out.println("\n--- Дроби ---");
        System.out.println("(если знаменатель отрицательный, знак переносится в числитель)");
        Fraction a = readFraction("первой");
        Fraction b = readFraction("второй");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + a.plus(b));
        System.out.println("a * b = " + a.times(b));
        System.out.printf("a как double = %.4f, как int = %d%n", a.doubleValue(), a.intValue());
        System.out.println("После операций a и b не изменились: " + a + ", " + b
                + " (дробь неизменяема, операции возвращают новые объекты)");
    }

    private static Fraction readFraction(String which) {
        while (true) {
            int num = ConsoleInput.readInt("Числитель " + which + " дроби: ");
            int den = ConsoleInput.readInt("Знаменатель " + which + " дроби: ");
            try {
                return new Fraction(num, den);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите дробь заново.");
            }
        }
    }

    // ---------- сложение ----------
    private static void sumDemo() {
        System.out.println("\n--- Сложение (метод принимает Number...) ---");
        System.out.printf("2 + 3/5 + 2.3 = %.4f%n",
                Calculator.sum(2, new Fraction(3, 5), 2.3));
        System.out.printf("3.6 + 49/12 + 3 + 3/2 = %.4f%n",
                Calculator.sum(3.6, new Fraction(49, 12), 3, new Fraction(3, 2)));
        System.out.printf("1/3 + 1 = %.4f%n",
                Calculator.sum(new Fraction(1, 3), 1));

        while (true) {
            String line = ConsoleInput.readNonEmpty(
                    "Свои числа через пробел (целые, десятичные 2.5, дроби 3/5): ");
            try {
                List<Number> numbers = new ArrayList<>();
                for (String token : line.trim().split("\\s+")) {
                    numbers.add(parseNumber(token));
                }
                double result = Calculator.sum(numbers.toArray(new Number[0]));
                System.out.printf("Сумма = %.4f%n", result);
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
            }
        }
    }

    private static Number parseNumber(String token) {
        int slash = token.indexOf('/');
        if (slash >= 0) {
            return new Fraction(Long.parseLong(token.substring(0, slash)),
                    Long.parseLong(token.substring(slash + 1)));
        }
        if (token.contains(".")) {
            return Double.parseDouble(token);
        }
        return Long.parseLong(token);
    }

    // ---------- города ----------
    private static void buildDemoMap() {
        // Карта-пример. Замените на карту из вашей задачи 1.3.3.
        City a = addToMap(new City("A"));
        City b = addToMap(new City("B"));
        City c = addToMap(new City("C"));
        City d = addToMap(new City("D"));
        City e = addToMap(new City("E"));
        City f = addToMap(new City("F"));
        a.addRoad(b, 4);
        b.addRoad(c, 1);
        b.addRoad(d, 5);
        c.addRoad(d, 3);
        d.addRoad(a, 6);
        e.addRoad(c, 4);
        e.addRoad(b, 7);
        f.addRoad(e, 2);
    }

    private static City addToMap(City city) {
        CITIES.put(city.getName(), city);
        return city;
    }

    private static City readCity(String prompt) {
        while (true) {
            String name = ConsoleInput.readNonEmpty(prompt);
            City city = CITIES.get(name);
            if (city != null) {
                return city;
            }
            System.out.println("Города '" + name + "' нет. Доступны: " + CITIES.keySet());
        }
    }

    private static void printMap() {
        for (City city : CITIES.values()) {
            System.out.println(city);
        }
    }

    private static void citiesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Города и дороги ---");
            System.out.println("1. Показать карту");
            System.out.println("2. Добавить город");
            System.out.println("3. Добавить дорогу");
            System.out.println("4. Удалить дорогу");
            System.out.println("0. Назад");
            switch (ConsoleInput.readInt("Ваш выбор: ", 0, 4)) {
                case 1:
                    printMap();
                    break;
                case 2:
                    addCity();
                    break;
                case 3:
                    addRoad();
                    break;
                case 4:
                    removeRoad();
                    break;
                default:
                    back = true;
            }
        }
    }

    private static void addCity() {
        String name = ConsoleInput.readNonEmpty("Название города: ");
        if (CITIES.containsKey(name)) {
            System.out.println("Город с таким названием уже есть.");
            return;
        }
        int type = ConsoleInput.readInt("Дороги: 1 - односторонние, 2 - двусторонние: ", 1, 2);
        addToMap(type == 2 ? new TwoWayCity(name) : new City(name));
        System.out.println("Город добавлен.");
    }

    private static void addRoad() {
        City from = readCity("Откуда: ");
        City to = readCity("Куда: ");
        int cost = ConsoleInput.readInt("Стоимость: ", 1, 1_000_000);
        try {
            from.addRoad(to, cost);
            System.out.println("Дорога добавлена.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void removeRoad() {
        City from = readCity("Откуда: ");
        City to = readCity("Куда: ");
        System.out.println(from.removeRoad(to) ? "Дорога удалена." : "Такой дороги нет.");
    }

    // ---------- маршрут ----------
    private static void routeDemo() {
        System.out.println("\n--- Маршрут ---");
        if (CITIES.containsKey("F") && CITIES.containsKey("D")) {
            System.out.println("По заданию, из F в D: " + new Route(CITIES.get("F"), CITIES.get("D")));
        }
        City from = readCity("Город начала: ");
        City to = readCity("Город конца: ");
        Route route = new Route(from, to);
        System.out.println("Маршрут: " + route);

        try {
            new Route(null, to);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка null -> ошибка: " + e.getMessage());
        }

        route.setTo(readCity("Меняем конец маршрута. Новый город конца: "));
        System.out.println("Маршрут: " + route);
    }

    // ---------- equals для городов ----------
    private static void equalsDemo() {
        System.out.println("\n--- Сравнение городов ---");
        City t = new City("T");
        City p = new City("P", new City.Road(t, 5));
        TwoWayCity q = new TwoWayCity("Q");
        q.addRoad(t, 5);
        System.out.println(p);
        System.out.println(q);
        System.out.println("p.equals(q) = " + p.equals(q) + " (одинаковый набор путей)");
        System.out.println("q.equals(p) = " + q.equals(p) + " (City и TwoWayCity сравнимы)");
        System.out.println("p == q      = " + (p == q) + " (это разные объекты)");

        q.removeRoad(t);
        q.addRoad(t, 7);
        System.out.println("Изменили цену у Q: p.equals(q) = " + p.equals(q));

        System.out.println("Сравните два города карты:");
        City x = readCity("Первый: ");
        City y = readCity("Второй: ");
        System.out.println(x.getName() + ".equals(" + y.getName() + ") = " + x.equals(y));
    }

    // ---------- клонирование точки ----------
    private static void cloneDemo() {
        System.out.println("\n--- Клонирование точки ---");
        double x = ConsoleInput.readDouble("x: ");
        double y = ConsoleInput.readDouble("y: ");
        Point original = new Point(x, y);
        Point copy = original.clone();
        System.out.println("original = " + original + ", copy = " + copy);
        System.out.println("original == copy      : " + (original == copy));
        System.out.println("original.equals(copy) : " + original.equals(copy));

        Point alias = original;       // просто вторая ссылка на тот же объект
        alias.setX(x + 100);
        System.out.println("Через alias изменили x -> original = " + original);

        copy.setY(y + 100);
        System.out.println("Изменили y у копии -> copy = " + copy + ", original = " + original
                + " (копия независима)");
    }

    @Override
    public String toString() {
        return "Main";
    }
}
