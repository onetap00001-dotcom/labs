package ru.voronin.lab5;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SymmetricDifference<T> {
    private final List<T> first;
    private final List<T> second;

    public SymmetricDifference(List<T> first, List<T> second) {
        this.first = new ArrayList<>(first);
        this.second = new ArrayList<>(second);
    }

    public List<T> build() {
        Set<T> result = new LinkedHashSet<>(first);
        result.addAll(second);              // объединение
        Set<T> common = new LinkedHashSet<>(first);
        common.retainAll(second);           // пересечение
        result.removeAll(common);           // объединение минус пересечение
        return new ArrayList<>(result);
    }

    @Override
    public String toString() {
        return "L1=" + first + ", L2=" + second;
    }
}
