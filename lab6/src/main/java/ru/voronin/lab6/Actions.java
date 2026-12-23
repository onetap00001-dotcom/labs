package ru.voronin.lab6;

/** Пример класса с методами для {@link Invoke}. */
public class Actions {
    /** Создаёт объект. */
    public Actions() {
    }

    /** Поле counter. */
    private int counter;

    /** Увеличивает счётчик, вызывается обработчиком. */
    @Invoke
    public void increment() {
        counter++;
        System.out.println("Вызван increment()");
    }

    /** Не помечен, поэтому обработчик его не вызывает. */
    public void skipped() {
        System.out.println("Этот метод не должен вызываться");
    }

    /**
     * Возвращает счётчик.
     *
     * @return число вызовов increment
     */
    public int getCounter() {
        return counter;
    }
}
