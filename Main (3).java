import java.util.ArrayList;
import java.util.List;

// Лабораторная работа 2, вариант 5
// Задания: 1(1,3), 2(1), 3(3), 4(8), 5(5)
public class Main {
    public static void main(String[] args) {

        System.out.println("===== Задание 1.1 - Точки =====");
        Point p1 = new Point(3, 5);
        Point p2 = new Point(-2, 7);
        Point p3 = new Point(0, 0);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println();
        System.out.println("===== Задание 1.3 - Имена =====");
        Name name1 = new Name(null, "Клеопатра", null);
        Name name2 = new Name("Пушкин", "Александр", "Сергеевич");
        Name name3 = new Name("Маяковский", "Владимир", null);
        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name3);

        System.out.println();
        System.out.println("===== Задание 2.1 - Линии =====");
        Line line1 = new Line(new Point(1, 3), new Point(23, 8));
        Line line2 = new Line(new Point(5, 10), new Point(25, 10));
        Line line3 = new Line(line1.getStart(), line2.getEnd());

        System.out.println("До изменений:");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);

        line1.getStart().setX(100);
        line1.getStart().setY(100);
        line2.getEnd().setX(-50);
        line2.getEnd().setY(-50);

        System.out.println("После изменения координат (п.4), линия 3 тоже поменялась:");
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);

        line1.setStart(new Point(1, 1));

        System.out.println("После замены точки на новую (п.5), линия 3 НЕ поменялась:");
        System.out.println(line1);
        System.out.println(line3);

        System.out.println();
        System.out.println("===== Задание 3.3 - Города =====");
        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");

        a.addRoad(b, 5);
        a.addRoad(f, 1);
        f.addRoad(b, 1);
        b.addRoad(c, 3);
        f.addRoad(e, 2);
        e.addRoad(c, 4);
        a.addRoad(d, 6);
        e.addRoad(d, 2);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);

        System.out.println();
        System.out.println("===== Задание 4.8 - Города (два способа создания) =====");
        City moscow = new City("Москва");
        System.out.println(moscow);

        List<City> spbRoads = new ArrayList<City>();
        List<Integer> spbPrices = new ArrayList<Integer>();
        spbRoads.add(moscow);
        spbPrices.add(700);
        City spb = new City("Санкт-Петербург", spbRoads, spbPrices);
        System.out.println(spb);

        System.out.println();
        System.out.println("===== Задание 5.5 - Дроби =====");
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 3);
        Fraction f3 = new Fraction(1, 2);

        System.out.println(f1 + " + " + f2 + " = " + f1.sum(f2));
        System.out.println(f1 + " - " + f2 + " = " + f1.minus(f2));
        System.out.println(f1 + " * " + f2 + " = " + f1.multiply(f2));
        System.out.println(f1 + " / " + f2 + " = " + f1.div(f2));

        Fraction result = f1.sum(f2).div(f3).minus(5);
        System.out.println("f1.sum(f2).div(f3).minus(5) = " + result);
    }
}
