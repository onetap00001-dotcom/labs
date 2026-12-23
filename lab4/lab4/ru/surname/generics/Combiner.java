package ru.surname.generics;

@FunctionalInterface
public interface Combiner<T> {
    T combine(T first, T second);
}
