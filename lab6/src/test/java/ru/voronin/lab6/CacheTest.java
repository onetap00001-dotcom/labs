package ru.voronin.lab6;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CacheTest {
    @Cache
    private static class Empty {
    }

    @Cache({"users", "orders", "products"})
    private static class Several {
    }

    private List<String> calls;
    private CacheService service;

    public CacheTest() {
    }

    @BeforeEach
    void setUp() {
        calls = new ArrayList<>();
        service = new CacheService((region, key, value) -> calls.add(region + ":" + key + "=" + value));
    }

    @Test
    void readsRegions() {
        Assertions.assertEquals(List.of("users", "orders"), Handlers.cacheRegions(Sample.class));
    }

    @Test
    void emptyArrayDisablesCaching() {
        Assertions.assertFalse(service.save(Empty.class, "id", 1));
        Assertions.assertTrue(calls.isEmpty());
    }

    @Test
    void savesIntoEveryRegion() {
        Assertions.assertTrue(service.save(Several.class, "id", 1));
        Assertions.assertEquals(List.of("users:id=1", "orders:id=1", "products:id=1"), calls);
    }
}
