package ru.voronin.lab6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Управляет попаданием полей в строковое представление. */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface ToString {
    /**
     * Свойство аннотации.
     *
     * @return YES - включать, NO - не включать
     */
    Mode value() default Mode.YES;
}
