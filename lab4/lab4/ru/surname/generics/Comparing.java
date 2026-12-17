package ru.surname.generics;

/**
 * Задание 1.3: «Сравнимое». T - тип объекта, с которым сравниваем.
 * Тип можно менять, не трогая сам интерфейс.
 */
@FunctionalInterface
public interface Comparing<T> {
    int compare(T other);
}
