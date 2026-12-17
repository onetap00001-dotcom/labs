package ru.surname.main;

/**
 * Задание 5.1 (блок 2.5): сумма набора чисел.
 */
public final class Calculator {

    private Calculator() {
    }

    public static double sum(Number... numbers) {
        double result = 0;
        for (Number n : numbers) {
            if (n == null) {
                throw new IllegalArgumentException("Среди слагаемых есть null");
            }
            result += n.doubleValue(); // полиморфизм: у каждого Number своя реализация
        }
        return result;
    }

    @Override
    public String toString() {
        return "Calculator";
    }
}
