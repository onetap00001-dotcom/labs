package ru.surname.generics;

@FunctionalInterface
public interface Creator<P> {
    P create();
}
