package ru.voronin.geography;

/**
 * Подвид города с двусторонними дорогами (нужен для сравнения в 6.5).
 */
public class TwoWayCity extends City {

    public TwoWayCity(String name) {
        super(name);
    }

    public TwoWayCity(String name, Road... initialRoads) {
        super(name);
        for (Road road : initialRoads) {
            connect(road.getDestination(), road.getCost());
        }
    }

    @Override
    public void addRoad(City to, int cost) {
        connect(to, cost);
    }

    @Override
    public boolean removeRoad(City to) {
        boolean removed = removeOneWay(to);
        if (to != null) {
            removed |= to.removeOneWay(this);
        }
        return removed;
    }

    private void connect(City to, int cost) {
        addOneWay(to, cost);            // туда
        try {
            to.addOneWay(this, cost);   // обратно
        } catch (RuntimeException e) {
            removeOneWay(to);           // откат, чтобы не осталась «половина» дороги
            throw e;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " [двусторонние дороги]";
    }
}
