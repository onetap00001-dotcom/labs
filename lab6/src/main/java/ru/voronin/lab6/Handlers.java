package ru.voronin.lab6;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

public final class Handlers {
    private Handlers() {
    }

    public static int invokeAll(Object target) {
        int count = 0;
        for (Method method : target.getClass().getDeclaredMethods()) {
            if (!method.isAnnotationPresent(Invoke.class)) {
                continue;
            }
            if (method.getParameterCount() != 0) {
                throw new IllegalArgumentException("У метода есть параметры: " + method.getName());
            }
            try {
                method.setAccessible(true);
                method.invoke(target);
                count++;
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new IllegalStateException("Не удалось вызвать " + method.getName(), e);
            }
        }
        return count;
    }

    public static String defaultName(Class<?> type) {
        Default a = type.getAnnotation(Default.class);
        return a == null ? "Аннотации нет" : a.value().getName();
    }

    public static String stringOf(Object target) {
        Class<?> type = target.getClass();
        ToString onClass = type.getAnnotation(ToString.class);
        StringJoiner result = new StringJoiner(", ", type.getSimpleName() + "{", "}");
        for (Field field : type.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) {
                continue;
            }
            ToString own = field.getAnnotation(ToString.class);
            ToString effective = own != null ? own : onClass;
            if (effective != null && effective.value() == Mode.NO) {
                continue;
            }
            try {
                field.setAccessible(true);
                result.add(field.getName() + "=" + field.get(target));
            } catch (IllegalAccessException e) {
                throw new IllegalStateException(e);
            }
        }
        return result.toString();
    }

    public static List<Class<?>> validatedTypes(Class<?> type) {
        Validate a = type.getAnnotation(Validate.class);
        return a == null ? List.of() : Arrays.asList(a.value());
    }

    public static String twoValues(Class<?> type) {
        Two a = type.getAnnotation(Two.class);
        return a == null ? "Аннотации нет" : "first=" + a.first() + ", second=" + a.second();
    }

    public static List<String> cacheRegions(Class<?> type) {
        Cache a = type.getAnnotation(Cache.class);
        return a == null ? List.of() : List.of(a.value());
    }
}
