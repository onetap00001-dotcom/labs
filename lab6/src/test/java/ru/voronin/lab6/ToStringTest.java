package ru.voronin.lab6;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ToStringTest {
    private String result;

    public ToStringTest() {
    }

    @BeforeEach
    void setUp() {
        result = Handlers.stringOf(new User("ivan", "secret", 20));
    }

    @Test
    void includesYesAndUnannotatedFields() {
        Assertions.assertTrue(result.contains("age=20"));
        Assertions.assertTrue(result.contains("login=ivan"));
    }

    @Test
    void excludesNoFields() {
        Assertions.assertFalse(result.contains("password"));
        Assertions.assertFalse(result.contains("secret"));
    }
}
