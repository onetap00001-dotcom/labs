package ru.voronin.lab6;

@Default(String.class)
@Validate({Integer.class, String.class})
@Two(first = "пример", second = 42)
@Cache({"users", "orders"})
public class Sample {
    public Sample() {
    }
}
