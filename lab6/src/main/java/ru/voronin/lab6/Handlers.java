package ru.voronin.lab6;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

/** Обработчики аннотаций через Reflection API. */
public final class Handlers {
    /** Запрещает создание объектов. */
    private Handlers() {
    }

    /**
     * Вызывает все методы без параметров, помеченные {@link Invoke}.
     *
     * @param target объект
     * @return количество вызванных методов
     * @throws IllegalArgumentException если у помеченного метода есть параметры
     * @throws IllegalStateException    если метод не удалось выполнить
     * @throws NullPointerException     если target равен null
     */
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

    /**
     * Возвращает имя класса по умолчанию из {@link Default}.
     *
     * @param type проверяемый класс
     * @return имя класса или сообщение об отсутствии аннотации
     * @throws NullPointerException если type равен null
     */
    public static String defaultName(Class<?> type) {
        Default a = type.getAnnotation(Default.class);
        return a == null ? "Аннотации нет" : a.value().getName();
    }

    /**
     * Строит строку из полей с учётом {@link ToString}.
     * Аннотация поля важнее аннотации класса, без аннотаций поле включается.
     *
     * @param target объект
     * @return строковое представление
     * @throws NullPointerException  если target равен null
     * @throws IllegalStateException если значение поля нельзя прочитать
     */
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

    /**
     * Возвращает типы из {@link Validate}.
     *
     * @param type проверяемый класс
     * @return список типов, пустой если аннотации нет
     * @throws NullPointerException если type равен null
     */
    public static List<Class<?>> validatedTypes(Class<?> type) {
        Validate a = type.getAnnotation(Validate.class);
        return a == null ? List.of() : Arrays.asList(a.value());
    }

    /**
     * Читает свойства {@link Two}.
     *
     * @param type проверяемый класс
     * @return описание значений
     * @throws NullPointerException если type равен null
     */
    public static String twoValues(Class<?> type) {
        Two a = type.getAnnotation(Two.class);
        return a == null ? "Аннотации нет" : "first=" + a.first() + ", second=" + a.second();
    }

    /**
     * Возвращает области из {@link Cache}.
     *
     * @param type проверяемый класс
     * @return список областей, пустой если их нет
     * @throws NullPointerException если type равен null
     */
    public static List<String> cacheRegions(Class<?> type) {
        Cache a = type.getAnnotation(Cache.class);
        return a == null ? List.of() : List.of(a.value());
    }
}
