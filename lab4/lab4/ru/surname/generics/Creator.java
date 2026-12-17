package ru.surname.generics;

/** Задание 3.4: способ создания результирующей коллекции типа P. */
@FunctionalInterface
public interface Creator<P> {
    P create();
}
