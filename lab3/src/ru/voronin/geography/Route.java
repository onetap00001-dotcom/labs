package ru.voronin.geography;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Map;

/**
 * Задание 2.5. Конструктор и сеттеры работают за O(1),
 * сам путь ищется только по запросу в getPath().
 */
public class Route {
    private City from;
    private City to;

    public Route(City from, City to) {
        setFrom(from);
        setTo(to);
    }

    public City getFrom() {
        return from;
    }

    public City getTo() {
        return to;
    }

    public void setFrom(City from) {
        if (from == null) {
            throw new IllegalArgumentException("Город начала маршрута не может быть null");
        }
        this.from = from;
    }

    public void setTo(City to) {
        if (to == null) {
            throw new IllegalArgumentException("Город конца маршрута не может быть null");
        }
        this.to = to;
    }

    /** Поиск в ширину: путь через наименьшее число городов. Нет пути - пустой массив. */
    public City[] getPath() {
        if (from == to) {
            return new City[]{from};
        }
        // IdentityHashMap: города сравниваются по ссылке (у City equals по дорогам)
        Map<City, City> previous = new IdentityHashMap<>();
        Deque<City> queue = new ArrayDeque<>();
        previous.put(from, null);
        queue.add(from);

        while (!queue.isEmpty()) {
            City current = queue.poll();
            for (City.Road road : current.getRoads()) {
                City next = road.getDestination();
                if (previous.containsKey(next)) {
                    continue;
                }
                previous.put(next, current);
                if (next == to) {
                    return buildPath(previous);
                }
                queue.add(next);
            }
        }
        return new City[0];
    }

    private City[] buildPath(Map<City, City> previous) {
        LinkedList<City> path = new LinkedList<>();
        for (City c = to; c != null; c = previous.get(c)) {
            path.addFirst(c);
        }
        return path.toArray(new City[0]);
    }

    @Override
    public String toString() {
        City[] path = getPath();
        if (path.length == 0) {
            return "Путь из " + from.getName() + " в " + to.getName() + " не найден";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.length; i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(path[i].getName());
        }
        return sb.toString();
    }
}
