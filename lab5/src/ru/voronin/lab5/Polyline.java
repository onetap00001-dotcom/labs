package ru.voronin.lab5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Polyline {
    private final Point[] points;

    public Polyline(Point... points) {
        this.points = points.clone();
    }

    public static Polyline fromPoints(List<Point> source) {
        return new Polyline(source.stream()
                .distinct()
                .sorted(Comparator.comparingInt(Point::getX))
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .toArray(Point[]::new));
    }

    @Override
    public String toString() {
        return "Линия " + Arrays.stream(points)
                .map(Point::toString)
                .collect(Collectors.joining(",", "[", "]"));
    }
}
