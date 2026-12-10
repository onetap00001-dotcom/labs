package ru.surname.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class ConsoleInput {
    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleInput() {
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            System.out.println("\nВвод завершён.");
            System.exit(0);
        }
        return SCANNER.nextLine();
    }

    public static String readNonEmpty(String prompt) {
        while (true) {
            String line = readLine(prompt).trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Строка не должна быть пустой.");
        }
    }

    public static int readInt(String prompt) {
        return readInt(prompt, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt).trim();
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Число должно быть от " + min + " до " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Это не целое число, попробуйте ещё раз.");
            }
        }
    }

    /** Целые числа через пробел или запятую. */
    public static List<Integer> readIntList(String prompt, boolean allowEmpty) {
        while (true) {
            String line = readLine(prompt).trim();
            List<Integer> result = new ArrayList<>();
            if (line.isEmpty()) {
                if (allowEmpty) {
                    return result;
                }
                System.out.println("Нужно ввести хотя бы одно число.");
                continue;
            }
            try {
                for (String token : line.split("[\\s,]+")) {
                    result.add(Integer.parseInt(token));
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: все значения должны быть целыми числами.");
            }
        }
    }

    public static List<String> readWords(String prompt) {
        String line = readNonEmpty(prompt);
        List<String> words = new ArrayList<>();
        for (String token : line.split("\\s+")) {
            words.add(token);
        }
        return words;
    }

    @Override
    public String toString() {
        return "ConsoleInput";
    }
}
