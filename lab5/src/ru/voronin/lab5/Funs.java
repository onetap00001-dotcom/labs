package ru.voronin.lab5;

public final class Funs {
    private Funs() {
    }

    public static void meowsCare(Meowable... items) {
        for (int i = 0; i < 5; i++) {
            for (Meowable m : items) m.meow();
        }
    }
}
