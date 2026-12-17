package ru.voronin.geometry;

import java.util.Objects;

/**
 * Задание 8.4: клонирование точки (с equals по координатам из 6.2).
 */
public class Point implements Cloneable {
    private double x;
    private double y;

    public Point() {
        this(0, 0);
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Point other = (Point) obj;
        return Double.compare(x, other.x) == 0 && Double.compare(y, other.y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public Point clone() {
        try {
            // super.clone() создаёт новый объект и копирует поля (для double этого достаточно)
            return (Point) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Point реализует Cloneable, сюда попасть нельзя", e);
        }
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}
