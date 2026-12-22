package ru.voronin.lab5;

public class Applicant {
    private final String surname;
    private final String name;
    private final int first;
    private final int second;

    public Applicant(String surname, String name, int first, int second) {
        if (surname.length() > 20 || name.length() > 15)
            throw new IllegalArgumentException("Слишком длинная фамилия или имя");
        if (first < 0 || first > 100 || second < 0 || second > 100)
            throw new IllegalArgumentException("Баллы должны быть от 0 до 100");
        this.surname = surname;
        this.name = name;
        this.first = first;
        this.second = second;
    }

    public boolean failed() {
        return first < 30 || second < 30;
    }

    public String fullName() {
        return surname + " " + name;
    }

    @Override
    public String toString() {
        return fullName() + " " + first + " " + second;
    }
}
