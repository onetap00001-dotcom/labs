package ru.voronin.lab5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PhoneBook {
    private final Path path;

    public PhoneBook(Path path) {
        this.path = path;
    }

    public Map<Integer, List<String>> group() throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .map(s -> s.replace("\uFEFF", "").split(":", -1))
                    // без номера или с неверным форматом - пропускаем
                    .filter(p -> p.length == 2 && !p[0].isBlank() && p[1].trim().matches("\\d{1,9}"))
                    .collect(Collectors.groupingBy(
                            p -> Integer.parseInt(p[1].trim()),
                            LinkedHashMap::new,
                            Collectors.mapping(p -> capitalize(p[0].trim()), Collectors.toList())));
        }
    }

    private static String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    @Override
    public String toString() {
        return "Файл: " + path;
    }
}
