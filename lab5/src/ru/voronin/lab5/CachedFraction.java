package ru.voronin.lab5;

public class CachedFraction implements FractionOperations {
    private final Fraction fraction;
    private Double cache; // null = ещё не вычисляли

    public CachedFraction(int numerator, int denominator) {
        this.fraction = new Fraction(numerator, denominator);
    }

    @Override
    public double value() {
        if (cache == null) cache = fraction.value();
        return cache;
    }

    @Override
    public void setNumerator(int numerator) {
        fraction.setNumerator(numerator);
        cache = null;
    }

    @Override
    public void setDenominator(int denominator) {
        fraction.setDenominator(denominator);
        cache = null;
    }

    @Override
    public String toString() {
        return fraction.toString();
    }
}
