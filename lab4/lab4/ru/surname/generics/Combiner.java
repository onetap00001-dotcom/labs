package ru.surname.generics;

/** Задание 3.3: способ слить два значения типа T в одно. */
@FunctionalInterface
public interface Combiner<T> {
    T combine(T first, T second);
}
