package ru.voronin.lab6;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Тесты строкового представления по {@link ToString}. */
public class ToStringTest {
    /** Проверяемая строка. */
    private String result;

    /** Создаёт тест. */
    public ToStringTest() {
    }

    /** Готовит данные перед тестом. */
    @BeforeEach
    void setUp() {
        result = Handlers.stringOf(new User("ivan", "secret", 20));
    }

    /** Поля YES и без аннотации есть в строке. */
    @Test
    void includesYesAndUnannotatedFields() {
        Assertions.assertTrue(result.contains("age=20"));     // @ToString(Mode.YES)
        Assertions.assertTrue(result.contains("login=ivan")); // без аннотации
    }

    /** Поле NO не выводится. */
    @Test
    void excludesNoFields() {
        Assertions.assertFalse(result.contains("password"));
        Assertions.assertFalse(result.contains("secret"));
    }
}
