package ru.surname.model;

import ru.surname.generics.Comparing;

public class Person implements Comparing<Person> {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
        }
        this.name = name.trim();
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compare(Person other) {
        return Integer.compare(age, other.age);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
