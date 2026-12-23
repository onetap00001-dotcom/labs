package ru.voronin.lab6;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Тесты аннотации {@link Cache}. */
public class CacheTest {
    /** Класс с пустым списком областей. */
    @Cache
    private static class Empty {
    }

    /** Класс с тремя областями. */
    @Cache({"users", "orders", "products"})
    private static class Several {
    }

    /** Обращения к кешу. */
    private List<String> calls;
    /** Тестируемый сервис. */
    private CacheService service;

    /** Создаёт тест. */
    public CacheTest() {
    }

    /** Готовит данные перед тестом. */
    @BeforeEach
    void setUp() {
        calls = new ArrayList<>();
        // подстановка вместо настоящего кеша: только запоминает обращения
        service = new CacheService((region, key, value) -> calls.add(region + ":" + key + "=" + value));
    }

    /** Области читаются из аннотации. */
    @Test
    void readsRegions() {
        Assertions.assertEquals(List.of("users", "orders"), Handlers.cacheRegions(Sample.class));
    }

    /** Пустой массив отключает кеширование. */
    @Test
    void emptyArrayDisablesCaching() {
        Assertions.assertFalse(service.save(Empty.class, "id", 1));
        Assertions.assertTrue(calls.isEmpty());
    }

    /** Значение сохраняется в каждую область. */
    @Test
    void savesIntoEveryRegion() {
        Assertions.assertTrue(service.save(Several.class, "id", 1));
        Assertions.assertEquals(List.of("users:id=1", "orders:id=1", "products:id=1"), calls);
    }
}
