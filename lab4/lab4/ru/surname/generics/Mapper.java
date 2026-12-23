package ru.surname.generics;

@FunctionalInterface
public interface Mapper<T, P> {
    P apply(T value);
}
