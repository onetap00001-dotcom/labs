package ru.voronin.lab6;

import java.util.HashMap;
import java.util.Map;

/** Кеш в памяти на основе Map. */
public class MapCacheStore implements CacheStore {
    /** Данные кеша. */
    private final Map<String, Object> data = new HashMap<>();

    /** Создаёт пустой кеш. */
    public MapCacheStore() {
    }

    /**
     * Кладёт значение в память под составным ключом «область:ключ».
     *
     * @param region область
     * @param key    ключ
     * @param value  значение
     */
    @Override
    public void put(String region, String key, Object value) {
        data.put(region + ":" + key, value);
    }

    /**
     * Показывает содержимое кеша.
     *
     * @return пары «область:ключ=значение»
     */
    @Override
    public String toString() {
        return data.toString();
    }
}
