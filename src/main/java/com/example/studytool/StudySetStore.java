package com.example.studytool;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

@Service
public class StudySetStore {

    private final Path folder = Path.of("studysets");

    public StudySetStore() throws IOException {
        Files.createDirectories(folder);
    }

    // keeps letters (any script), digits, space, - and _ ; replaces the rest
    private String clean(String name) {
        return name.trim().replaceAll("[^\\p{L}\\p{N} _-]", "_");
    }

    public void save(String name, String language, String notes) throws IOException {
        String safe = clean(name);
        if (safe.isEmpty()) {
            return;
        }
        String content = language + "\n" + notes;
        Files.writeString(folder.resolve(safe + ".txt"), content, StandardCharsets.UTF_8);
    }

    public List<String> list() throws IOException {
        List<String> names = new ArrayList<>();
        try (Stream<Path> files = Files.list(folder)) {
            files.forEach(f -> {
                String n = f.getFileName().toString();
                if (n.endsWith(".txt")) {
                    names.add(n.substring(0, n.length() - 4));
                }
            });
        }
        Collections.sort(names);
        return names;
    }

    // returns {language, notes}, or null if the set doesn't exist
    public String[] load(String name) throws IOException {
        Path file = folder.resolve(clean(name) + ".txt");
        if (!Files.exists(file)) {
            return null;
        }
        String content = Files.readString(file, StandardCharsets.UTF_8);
        int i = content.indexOf('\n');
        if (i < 0) {
            return new String[] { content.trim(), "" };
        }
        return new String[] { content.substring(0, i).trim(), content.substring(i + 1) };
    }
    public void delete(String name) throws IOException {
        Files.deleteIfExists(folder.resolve(clean(name) + ".txt"));
    }
}