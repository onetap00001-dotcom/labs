package ru.voronin.lab6;

/** Класс, на котором показаны {@link Default}, {@link Validate}, {@link Two} и {@link Cache}. */
@Default(String.class)
@Validate({Integer.class, String.class})
@Two(first = "пример", second = 42)
@Cache({"users", "orders"})
public class Sample {
    /** Создаёт объект. */
    public Sample() {
    }
}
