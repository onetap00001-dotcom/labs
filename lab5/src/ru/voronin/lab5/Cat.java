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

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
