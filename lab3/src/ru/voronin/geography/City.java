package ru.voronin.geography;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Задания 1.10 (одна дорога между городами) и 6.5 (equals по набору дорог).
 * Дороги односторонние: addRoad(A, B) создаёт только A -> B.
 */
public class City {

    /** Неизменяемая дорога: куда ведёт и сколько стоит. */
    public static final class Road {
        private final City destination;
        private final int cost;

        public Road(City destination, int cost) {
            if (destination == null) {
                throw new IllegalArgumentException("Город назначения не может быть null");
            }
            if (cost <= 0) {
                throw new IllegalArgumentException("Стоимость дороги должна быть положительной");
            }
            this.destination = destination;
            this.cost = cost;
        }

        public City getDestination() {
            return destination;
        }

        public int getCost() {
            return cost;
        }

        @Override
        public String toString() {
            return destination.getName() + "(" + cost + ")";
        }
    }

    private final String name;
    private final List<Road> roads = new ArrayList<>();

    public City(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название города не может быть пустым");
        }
        this.name = name.trim();
    }

    /** Создание города с заранее заданными дорогами. */
    public City(String name, Road... initialRoads) {
        this(name);
        for (Road road : initialRoads) {
            addOneWay(road.getDestination(), road.getCost());
        }
    }

    public String getName() {
        return name;
    }

    public void addRoad(City to, int cost) {
        addOneWay(to, cost);
    }

    public boolean removeRoad(City to) {
        return removeOneWay(to);
    }

    public boolean hasRoadTo(City to) {
        return findRoad(to) != null;
    }

    public int getRoadCount() {
        return roads.size();
    }

    /** Обёртка только для чтения: снаружи список дорог испортить нельзя. */
    public List<Road> getRoads() {
        return Collections.unmodifiableList(roads);
    }

    // package-private + final: доступно TwoWayCity (тот же пакет), но не переопределяется
    final void addOneWay(City to, int cost) {
        if (to == null) {
            throw new IllegalArgumentException("Город назначения не может быть null");
        }
        if (to == this) {
            throw new IllegalArgumentException("Нельзя проложить дорогу из города в него же");
        }
        if (findRoad(to) != null) {
            throw new IllegalArgumentException(
                    "Дорога из " + name + " в " + to.name + " уже существует");
        }
        roads.add(new Road(to, cost));
    }

    final boolean removeOneWay(City to) {
        Iterator<Road> it = roads.iterator();
        while (it.hasNext()) {
            if (it.next().getDestination() == to) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // сравнение по ссылке (==), а не по equals: иначе equals вызывал бы equals
    // соседних городов и ушёл бы в бесконечную рекурсию на циклах A->B->A
    private Road findRoad(City to) {
        for (Road road : roads) {
            if (road.getDestination() == to) {
                return road;
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        // instanceof (а не getClass), чтобы City и TwoWayCity были сравнимы
        if (!(obj instanceof City)) {
            return false;
        }
        City other = (City) obj;
        if (roads.size() != other.roads.size()) {
            return false;
        }
        for (Road road : roads) {
            Road match = other.findRoad(road.getDestination());
            if (match == null || match.getCost() != road.getCost()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        // не зависит от порядка дорог; равные города дают равный хеш
        int sum = 0;
        for (Road road : roads) {
            sum += road.getCost();
        }
        return 31 * roads.size() + sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Город ").append(name).append(": ");
        if (roads.isEmpty()) {
            return sb.append("дорог нет").toString();
        }
        for (int i = 0; i < roads.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("-> ").append(roads.get(i));
        }
        return sb.toString();
    }
}
