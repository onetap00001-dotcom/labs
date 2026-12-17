package ru.surname.main;

import java.util.Scanner;

/**
 * Ввод с клавиатуры с проверкой: пока значение некорректно, вопрос повторяется.
 */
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

    public static double readDouble(String prompt) {
        while (true) {
            String line = readLine(prompt).trim().replace(',', '.');
            try {
                double value = Double.parseDouble(line);
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Нужно обычное число.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Это не число, попробуйте ещё раз.");
            }
        }
    }

    @Override
    public String toString() {
        return "ConsoleInput";
    }
}
