// Задание 5.5 - Дробь
// Все операции возвращают НОВУЮ дробь, исходные не трогаются
public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public Fraction sum(Fraction f) {
        int n = numerator * f.denominator + f.numerator * denominator;
        int d = denominator * f.denominator;
        return new Fraction(n, d);
    }

    public Fraction minus(Fraction f) {
        int n = numerator * f.denominator - f.numerator * denominator;
        int d = denominator * f.denominator;
        return new Fraction(n, d);
    }

    public Fraction multiply(Fraction f) {
        return new Fraction(numerator * f.numerator, denominator * f.denominator);
    }

    public Fraction div(Fraction f) {
        return new Fraction(numerator * f.denominator, denominator * f.numerator);
    }

    public Fraction sum(int n) {
        return sum(new Fraction(n, 1));
    }

    public Fraction minus(int n) {
        return minus(new Fraction(n, 1));
    }

    public Fraction multiply(int n) {
        return multiply(new Fraction(n, 1));
    }

    public Fraction div(int n) {
        return div(new Fraction(n, 1));
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}
