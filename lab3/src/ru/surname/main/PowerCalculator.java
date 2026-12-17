package ru.surname.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

/**
 * Задание 7.3: возведение в степень, статические методы по коротким именам.
 */
public final class PowerCalculator {

    private PowerCalculator() {
    }

    public static double power(String x, String y) {
        return pow(parseInt(x.trim()), parseInt(y.trim()));
    }

    @Override
    public String toString() {
        return "PowerCalculator";
    }
}
