package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class BookStorage {
    private final Path filePath = Path.of("books.txt");


    public void save(ReadingTracker tracker) {
        ArrayList<String> lines = new ArrayList<>();
        lines.add(String.valueOf(tracker.getGoal()));
        for (Book book : tracker.getBooks()) {
            lines.add(book.getTitle());
        }
        try {
            Files.write(filePath, lines);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error saving books");
        }
    }

    public ReadingTracker load() {
        if (!Files.exists(filePath)) {
            return null;
        }
        try {
            List<String> lines = Files.readAllLines(filePath);
            if (lines.isEmpty()) {
                return null;
            }
            int goal = Integer.parseInt(lines.get(0));
            ReadingTracker tracker = new ReadingTracker(goal);
            for (int i = 1; i < lines.size(); i++) {
                tracker.addBook(new Book(lines.get(i)));
            }
            return tracker;
        } catch (IOException e) {
            return null;
        }
    }

}

