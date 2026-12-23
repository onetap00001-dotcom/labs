package ru.voronin.lab6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Аннотация с двумя обязательными свойствами. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Two {
    /**
     * Свойство аннотации.
     *
     * @return строковое значение
     */
    String first();

    /**
     * Свойство аннотации.
     *
     * @return числовое значение
     */
    int second();
}
