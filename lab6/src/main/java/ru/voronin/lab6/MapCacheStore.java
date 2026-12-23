package ru.voronin.lab6;

import java.util.HashMap;
import java.util.Map;

public class MapCacheStore implements CacheStore {
    private final Map<String, Object> data = new HashMap<>();

    public MapCacheStore() {
    }

    @Override
    public void put(String region, String key, Object value) {
        data.put(region + ":" + key, value);
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
