package ru.voronin.lab6;

import java.util.List;
import java.util.Objects;

public class CacheService {
    private final CacheStore store;

    public CacheService(CacheStore store) {
        this.store = Objects.requireNonNull(store, "Хранилище не задано");
    }

    public boolean save(Class<?> type, String key, Object value) {
        List<String> regions = Handlers.cacheRegions(type);
        for (String region : regions) {
            store.put(region, key, value);
        }
        return !regions.isEmpty();
    }
}
