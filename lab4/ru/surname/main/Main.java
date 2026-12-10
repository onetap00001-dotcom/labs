package ru.surname.main;

import ru.surname.generics.Box;
import ru.surname.generics.BoxOperations;
import ru.surname.generics.Functions;
import ru.surname.model.Person;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.LinkedHashSet;

public class Main {

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== Лабораторная №4, вариант 2 =====");
            System.out.println("1. Обобщённая коробка (1.1)");
            System.out.println("2. Сравнимое (1.3)");
            System.out.println("3. Поиск максимума в коробках (2.2)");
            System.out.println("4. Функция map (3.1)");
            System.out.println("5. Фильтр (3.2)");
            System.out.println("6. Сокращение reduce (3.3)");
            System.out.println("7. Коллекционирование (3.4)");
            System.out.println("0. Выход");
            switch (ConsoleInput.readInt("Ваш выбор: ", 0, 7)) {
                case 1: boxDemo(); break;
                case 2: comparingDemo(); break;
                case 3: maxDemo(); break;
                case 4: mapDemo(); break;
                case 5: filterDemo(); break;
                case 6: reduceDemo(); break;
                case 7: collectDemo(); break;
                default: running = false;
            }
        }
        System.out.println("До свидания!");
    }

    private static void boxDemo() {
        System.out.println("\n--- Обобщённая коробка ---");
        int number = ConsoleInput.readInt("Целое число для коробки: ");
        Box<Integer> box = new Box<>();
        System.out.println(box + ", заполнена: " + box.isFull());
        box.put(number);
        System.out.println(box + ", заполнена: " + box.isFull());
        try {
            box.put(number + 1);
        } catch (IllegalStateException e) {
            System.out.println("Положили в полную коробку -> ошибка: " + e.getMessage());
        }
        int value = BoxOperations.takeValue(box); // приведение типа не нужно
        System.out.println("Достали из коробки: " + value);
        System.out.println(box + ", заполнена: " + box.isFull() + " (ссылка обнулена)");
        try {
            box.take();
        } catch (IllegalStateException e) {
            System.out.println("Взяли из пустой коробки -> ошибка: " + e.getMessage());
        }

        Box<String> textBox = new Box<>(ConsoleInput.readNonEmpty("Теперь строка для Box<String>: "));
        System.out.println(textBox + ", в верхнем регистре: " + textBox.take().toUpperCase());
    }

    private static void comparingDemo() {
        System.out.println("\n--- Сравнимое ---");
        Person first = readPerson("первого");
        Person second = readPerson("второго");
        int result = first.compare(second);
        System.out.println(first + ".compare(" + second + ") = " + result);
        System.out.println(result > 0 ? "Первый старше" : result < 0 ? "Первый младше" : "Ровесники");
    }

    private static Person readPerson(String which) {
        while (true) {
            String name = ConsoleInput.readNonEmpty("Имя " + which + ": ");
            int age = ConsoleInput.readInt("Возраст " + which + ": ");
            try {
                return new Person(name, age);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void maxDemo() {
        System.out.println("\n--- Поиск максимума ---");
        int count = ConsoleInput.readInt("Сколько коробок с числами (1-5): ", 1, 5);
        List<Box<? extends Number>> boxes = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            boxes.add(readNumberBox("Число для коробки " + i + " (целое или с точкой): "));
        }
        if (ConsoleInput.readInt("Добавить пустую коробку? 1 - да, 0 - нет: ", 0, 1) == 1) {
            boxes.add(new Box<Integer>());
        }
        System.out.println("Коробки: " + boxes);
        try {
            System.out.println("Максимум = " + BoxOperations.findMax(boxes));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println("Коробки после поиска (не опустошены): " + boxes);
    }

    private static Box<? extends Number> readNumberBox(String prompt) {
        while (true) {
            String text = ConsoleInput.readNonEmpty(prompt).replace(',', '.');
            try {
                if (text.contains(".")) {
                    Box<Double> doubleBox = new Box<Double>();
                    doubleBox.put(Double.parseDouble(text));
                    return doubleBox;
                }
                Box<Integer> intBox = new Box<Integer>();
                intBox.put(Integer.parseInt(text));
                return intBox;
            } catch (NumberFormatException e) {
                System.out.println("Это не число, попробуйте ещё раз.");
            }
        }
    }

    private static void mapDemo() {
        System.out.println("\n--- Функция map ---");
        List<String> words = ConsoleInput.readWords("Слова через пробел: ");
        List<Integer> lengths = Functions.map(words, w -> w.length());
        System.out.println("Длины строк: " + lengths);

        List<Integer> numbers = ConsoleInput.readIntList("Целые числа через пробел: ", false);
        List<Integer> abs = Functions.map(numbers, n -> Math.abs(n));
        System.out.println("Модули чисел: " + abs);

        List<int[]> arrays = readArrays();
        List<Integer> maxes = Functions.map(arrays, a -> maxOf(a));
        System.out.println("Максимумы массивов: " + maxes);
    }

    private static void filterDemo() {
        System.out.println("\n--- Фильтр (удаляются элементы, не прошедшие условие) ---");
        List<String> words = ConsoleInput.readWords("Слова через пробел: ");
        System.out.println("Без строк короче 3 символов: "
                + Functions.filter(words, w -> w.length() >= 3));

        List<Integer> numbers = ConsoleInput.readIntList("Целые числа через пробел: ", false);
        System.out.println("Без положительных: " + Functions.filter(numbers, n -> n <= 0));

        List<int[]> arrays = readArrays();
        List<int[]> noPositive = Functions.filter(arrays, a -> !hasPositive(a));
        System.out.println("Массивы без положительных элементов: " + formatArrays(noPositive));
    }

    private static void reduceDemo() {
        System.out.println("\n--- Сокращение ---");
        List<String> words = ConsoleInput.readWords("Слова через пробел: ");
        System.out.println("Одна строка: " + Functions.reduce(words, "", (a, b) -> a + b));

        List<Integer> numbers = ConsoleInput.readIntList("Целые числа через пробел: ", false);
        System.out.println("Сумма: " + Functions.reduce(numbers, 0, (a, b) -> a + b));

        List<Integer> empty = new ArrayList<>();
        System.out.println("Сумма пустого списка " + empty + " = "
                + Functions.reduce(empty, 0, (a, b) -> a + b) + " (без ошибок и без null)");

        int listsCount = ConsoleInput.readInt("Сколько списков чисел (1-5): ", 1, 5);
        List<List<Integer>> lists = new ArrayList<>();
        for (int i = 1; i <= listsCount; i++) {
            lists.add(ConsoleInput.readIntList("Список " + i + " (можно пустой): ", true));
        }
        List<Integer> sizes = Functions.map(lists, l -> l.size());
        int total = Functions.reduce(sizes, 0, (a, b) -> a + b);
        System.out.println("Списки: " + lists + ", размеры: " + sizes + ", всего элементов: " + total);
    }

    private static void collectDemo() {
        System.out.println("\n--- Коллекционирование ---");
        List<Integer> numbers = ConsoleInput.readIntList("Целые числа через пробел: ", false);
        List<List<Integer>> parts = Functions.collect(numbers,
                () -> {
                    List<List<Integer>> two = new ArrayList<>();
                    two.add(new ArrayList<>()); // 0 - неотрицательные
                    two.add(new ArrayList<>()); // 1 - отрицательные
                    return two;
                },
                (result, n) -> result.get(n >= 0 ? 0 : 1).add(n));
        System.out.println("Неотрицательные: " + parts.get(0) + ", отрицательные: " + parts.get(1));

        List<String> words = ConsoleInput.readWords("Слова через пробел (с повторами): ");
        Map<Integer, List<String>> byLength = Functions.collect(words,
                () -> new TreeMap<Integer, List<String>>(),
                (result, w) -> result.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w));
        System.out.println("Группы по длине: " + byLength);

        Set<String> unique = Functions.collect(words,
                () -> new LinkedHashSet<String>(),
                (result, w) -> result.add(w));
        System.out.println("Без повторов: " + unique);
    }

    private static List<int[]> readArrays() {
        int count = ConsoleInput.readInt("Сколько массивов целых (1-5): ", 1, 5);
        List<int[]> arrays = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            List<Integer> values = ConsoleInput.readIntList("Массив " + i + ": ", false);
            int[] array = new int[values.size()];
            for (int j = 0; j < array.length; j++) {
                array[j] = values.get(j);
            }
            arrays.add(array);
        }
        return arrays;
    }

    private static int maxOf(int[] array) {
        int max = array[0];
        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    private static boolean hasPositive(int[] array) {
        for (int value : array) {
            if (value > 0) {
                return true;
            }
        }
        return false;
    }

    private static String formatArrays(List<int[]> arrays) {
        List<String> parts = new ArrayList<>();
        for (int[] array : arrays) {
            parts.add(Arrays.toString(array));
        }
        return parts.toString();
    }

    @Override
    public String toString() {
        return "Main";
    }
}
