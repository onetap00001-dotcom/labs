package ru.voronin.lab5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Admission {
    private final List<Applicant> applicants = new ArrayList<>();

    public Admission(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        if (lines.isEmpty()) throw new IllegalArgumentException("Файл пуст");
        int n = Integer.parseInt(lines.get(0).replace("\uFEFF", "").trim());
        if (n < 0 || n > 500 || lines.size() - 1 < n)
            throw new IllegalArgumentException("Неверное количество N");
        for (int i = 1; i <= n; i++) {
            String[] p = lines.get(i).trim().split("\\s+");
            if (p.length != 4) throw new IllegalArgumentException("Неверная строка " + (i + 1));
            applicants.add(new Applicant(p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3])));
        }
    }

    public List<String> failed() {
        return applicants.stream().filter(Applicant::failed).map(Applicant::fullName).toList();
    }

    @Override
    public String toString() {
        return "Абитуриенты: " + applicants;
    }
}
