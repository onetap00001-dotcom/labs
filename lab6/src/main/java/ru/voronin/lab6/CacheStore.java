package ru.voronin.lab6;

public interface CacheStore {
    void put(String region, String key, Object value);
}
