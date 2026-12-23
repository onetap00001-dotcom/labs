package ru.voronin.lab6;

public class Actions {
    public Actions() {
    }

    private int counter;

    @Invoke
    public void increment() {
        counter++;
        System.out.println("Вызван increment()");
    }

    public void skipped() {
        System.out.println("Этот метод не должен вызываться");
    }

    public int getCounter() {
        return counter;
    }
}
