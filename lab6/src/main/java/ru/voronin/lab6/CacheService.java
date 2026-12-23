package ru.voronin.lab6;

import java.util.List;
import java.util.Objects;

/** Кеширует значения по областям из аннотации {@link Cache}. */
public class CacheService {
    /** Хранилище, в которое пишет сервис. */
    private final CacheStore store;

    /**
     * Создаёт сервис.
     *
     * @param store хранилище
     * @throws NullPointerException если store равен null
     */
    public CacheService(CacheStore store) {
        this.store = Objects.requireNonNull(store, "Хранилище не задано");
    }

    /**
     * Сохраняет значение во все области класса.
     *
     * @param type  класс с аннотацией
     * @param key   ключ
     * @param value значение
     * @return false, если областей нет и ничего не сохранено
     * @throws NullPointerException если type равен null
     */
    public boolean save(Class<?> type, String key, Object value) {
        List<String> regions = Handlers.cacheRegions(type);
        for (String region : regions) {
            store.put(region, key, value);
        }
        return !regions.isEmpty();
    }
}
