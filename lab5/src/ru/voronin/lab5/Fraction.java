package ru.voronin.lab5;

import java.util.Objects;

public class Fraction implements FractionOperations {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        check(numerator, denominator);
        this.numerator = numerator;
        this.denominator = denominator;
        normalizeSign();
    }

    @Override
    public double value() {
        System.out.println("  (вычисляю значение)");
        return (double) numerator / denominator;
    }

    @Override
    public void setNumerator(int numerator) {
        check(numerator, denominator);
        this.numerator = numerator;
    }

    @Override
    public void setDenominator(int denominator) {
        check(numerator, denominator);
        this.denominator = denominator;
        normalizeSign();
    }

    // знаменатель не может быть отрицательным: знак переносим в числитель
    private void normalizeSign() {
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    private static void check(int n, int d) {
        if (d == 0) throw new IllegalArgumentException("Знаменатель не может быть 0");
        // у MIN_VALUE нет положительной пары в int
        if (n == Integer.MIN_VALUE || d == Integer.MIN_VALUE)
            throw new IllegalArgumentException("Слишком маленькое число");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Fraction f)) return false;
        return numerator == f.numerator && denominator == f.denominator;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
