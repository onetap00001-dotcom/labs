package ru.surname.generics;

@FunctionalInterface
public interface Comparing<T> {
    int compare(T other);
}
