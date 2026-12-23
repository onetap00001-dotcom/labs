package ru.surname.generics;

@FunctionalInterface
public interface Condition<T> {
    boolean test(T value);
}
