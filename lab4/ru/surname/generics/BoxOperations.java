package ru.surname.generics;

import java.util.List;

/**
 * Задание 1.1 (метод, принимающий коробку) и 2.2 (поиск максимума).
 */
public final class BoxOperations {

    private BoxOperations() {
    }

    public static <T> T takeValue(Box<T> box) {
        return box.take();
    }

    public static double findMax(List<? extends Box<? extends Number>> boxes) {
        boolean found = false;
        double max = 0;
        for (Box<? extends Number> box : boxes) {
            Number value = box.peek();
            if (value == null) {
                continue;
            }
            double d = value.doubleValue();
            if (!found || d > max) {
                max = d;
                found = true;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("Все коробки пусты, максимума нет");
        }
        return max;
    }

    @Override
    public String toString() {
        return "BoxOperations";
    }
}
