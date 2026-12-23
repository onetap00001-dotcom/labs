package ru.surname.generics;

@FunctionalInterface
public interface Adder<P, V> {
    void add(P collection, V value);
}
