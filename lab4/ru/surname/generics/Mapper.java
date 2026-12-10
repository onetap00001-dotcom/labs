package ru.surname.generics;

/** Задание 3.1: единственный метод apply, превращает T в P. */
@FunctionalInterface
public interface Mapper<T, P> {
    P apply(T value);
}
