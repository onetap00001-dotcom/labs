import java.util.ArrayList;
import java.util.List;

// Задание 3.3 (Город) + Задание 4.8 (два способа создания)
public class City {
    private String name;
    private List<City> roadsTo;
    private List<Integer> prices;

    public City(String name) {
        this.name = name;
        this.roadsTo = new ArrayList<City>();
        this.prices = new ArrayList<Integer>();
    }

    // способ 2 (задание 4.8) - название + готовый список городов и цен
    public City(String name, List<City> roadsTo, List<Integer> prices) {
        this.name = name;
        this.roadsTo = roadsTo;
        this.prices = prices;
    }

    public String getName() {
        return name;
    }

    public void addRoad(City city, int price) {
        roadsTo.add(city);
        prices.add(price);
    }

    public String toString() {
        String result = name + ": ";
        for (int i = 0; i < roadsTo.size(); i++) {
            result = result + roadsTo.get(i).getName() + ":" + prices.get(i);
            if (i < roadsTo.size() - 1) {
                result = result + ", ";
            }
        }
        return result;
    }
}
