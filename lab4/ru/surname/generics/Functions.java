package ru.surname.generics;

import java.util.ArrayList;
import java.util.List;

/**
 * Задания 3.1-3.4: обобщённые методы. Типы T и P выводятся компилятором автоматически.
 */
public final class Functions {

    private Functions() {
    }

    public static <T, P> List<P> map(List<? extends T> list, Mapper<? super T, ? extends P> mapper) {
        List<P> result = new ArrayList<>(list.size());
        for (T item : list) {
            result.add(mapper.apply(item));
        }
        return result;
    }

    public static <T> List<T> filter(List<? extends T> list, Condition<? super T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static <T> T reduce(List<? extends T> list, T identity, Combiner<T> combiner) {
        if (identity == null) {
            throw new IllegalArgumentException("Начальное значение не может быть null");
        }
        T result = identity;
        for (T item : list) {
            result = combiner.combine(result, item);
            if (result == null) {
                throw new IllegalStateException("Combiner вернул null");
            }
        }
        return result;
    }

    public static <T, P> P collect(List<? extends T> list, Creator<P> creator, Adder<P, ? super T> adder) {
        P result = creator.create();
        if (result == null) {
            throw new IllegalStateException("Creator вернул null");
        }
        for (T item : list) {
            adder.add(result, item);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Functions";
    }
}
