package ru.surname.generics;

/** Задание 3.4: способ передать значение V в коллекцию типа P. */
@FunctionalInterface
public interface Adder<P, V> {
    void add(P collection, V value);
}
