package ru.surname.generics;

/** Задание 3.2: единственный метод test. */
@FunctionalInterface
public interface Condition<T> {
    boolean test(T value);
}
