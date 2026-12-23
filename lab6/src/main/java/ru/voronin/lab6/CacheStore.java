package ru.voronin.lab6;

/** Хранилище кеша. */
public interface CacheStore {
    /**
     * Сохраняет значение.
     *
     * @param region область
     * @param key    ключ
     * @param value  значение
     */
    void put(String region, String key, Object value);
}
