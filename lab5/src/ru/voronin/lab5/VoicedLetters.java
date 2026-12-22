package ru.voronin.lab5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VoicedLetters {
    private static final String VOICED = "бвгджзйлмнр";
    private final String text;

    public VoicedLetters(Path path) throws IOException {
        this.text = Files.readString(path).toLowerCase();
    }

    public Set<Character> find() {
        Map<Character, Integer> wordCount = new TreeMap<>(); // буква -> в скольких словах
        Matcher m = Pattern.compile("[а-яё]+(-[а-яё]+)*").matcher(text);
        while (m.find()) {
            Set<Character> letters = new HashSet<>(); // в одном слове буква считается один раз
            for (char c : m.group().toCharArray()) {
                if (VOICED.indexOf(c) >= 0) letters.add(c);
            }
            for (char c : letters) wordCount.merge(c, 1, Integer::sum);
        }
        Set<Character> result = new TreeSet<>();
        wordCount.forEach((letter, count) -> {
            if (count > 1) result.add(letter);
        });
        return result;
    }

    @Override
    public String toString() {
        return "Текст: " + text.strip();
    }
}
