package ru.voronin.math;

/**
 * Задания 1.4 (неизменяемость, знак), 3.1 (final), 4.2 (extends Number).
 */
public final class Fraction extends Number {
    private static final long serialVersionUID = 1L;

    private final long numerator;
    private final long denominator;

    public Fraction(long numerator) {
        this(numerator, 1);
    }

    public Fraction(long numerator, long denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        // знаменатель всегда положительный: знак переносим в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        // сокращаем дробь: 2/8 хранится как 1/4
        long g = gcd(Math.abs(numerator), denominator);
        this.numerator = numerator / g;
        this.denominator = denominator / g;
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a == 0 ? 1 : a;
    }

    public long getNumerator() {
        return numerator;
    }

    public long getDenominator() {
        return denominator;
    }

    // Операции не меняют this, а возвращают НОВУЮ дробь
    public Fraction plus(Fraction other) {
        return new Fraction(
                numerator * other.denominator + other.numerator * denominator,
                denominator * other.denominator);
    }

    public Fraction times(Fraction other) {
        return new Fraction(numerator * other.numerator, denominator * other.denominator);
    }

    // Обязательные методы абстрактного класса Number
    @Override
    public int intValue() {
        return (int) (numerator / denominator);
    }

    @Override
    public long longValue() {
        return numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
