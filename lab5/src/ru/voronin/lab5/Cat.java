package ru.voronin.lab5;

public class Cat implements Meowable {
    private final String name;

    public Cat(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Пустое имя");
        this.name = name.trim();
    }

    @Override
    public void meow() {
        System.out.println(name + ": мяу!");
    }

    public void meow(int n) {
        if (n < 1) throw new IllegalArgumentException("N должно быть не меньше 1");
        System.out.println(name + ": " + "мяу-".repeat(n - 1) + "мяу!");
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
