package ru.surname.generics;

/**
 * Задание 1.1: обобщённая коробка. T - тип хранимого объекта.
 */
public class Box<T> {
    private T item;

    public Box() {
    }

    public Box(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Нельзя положить null");
        }
        this.item = item;
    }

    public void put(T newItem) {
        if (newItem == null) {
            throw new IllegalArgumentException("Нельзя положить null");
        }
        if (item != null) {
            throw new IllegalStateException("Коробка уже заполнена: " + item);
        }
        item = newItem;
    }

    public T take() {
        if (item == null) {
            throw new IllegalStateException("Коробка пуста");
        }
        T result = item;
        item = null;
        return result;
    }

    public T peek() {
        return item;
    }

    public boolean isFull() {
        return item != null;
    }

    @Override
    public String toString() {
        return item == null ? "Box[пусто]" : "Box[" + item + "]";
    }
}
