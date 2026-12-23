package ru.voronin.main;

public final class Calculator {

    private Calculator() {
    }

    public static double sum(Number... numbers) {
        double result = 0;
        for (Number n : numbers) {
            if (n == null) {
                throw new IllegalArgumentException("Среди слагаемых есть null");
            }
            result += n.doubleValue();
        }
        return result;
    }

    @Override
    public String toString() {
        return "Calculator";
    }
}
