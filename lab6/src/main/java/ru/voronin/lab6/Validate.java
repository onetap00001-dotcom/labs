package ru.voronin.lab6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Перечисляет типы для проверки. */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
public @interface Validate {
    /**
     * Свойство аннотации.
     *
     * @return проверяемые типы
     */
    Class<?>[] value();
}
