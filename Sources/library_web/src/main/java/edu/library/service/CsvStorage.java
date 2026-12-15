package edu.library.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Reads and writes the project's editable CSV data files. */
final class CsvStorage {
    private final Path directory = Path.of("resources", "data");

    CsvStorage() {
        try {
            Files.createDirectories(directory);
            createIfMissing("books.csv", "book_id,title,author,category,date_created,total_copies,available_copies,damaged_copies");
            createIfMissing("users.csv", "user_id,name,username,password_hash,role");
            createIfMissing("reservations.csv", "reservation_id,user_id,book_id,reservation_date,status");
            createIfMissing("transactions.csv", "transaction_id,user_id,book_id,borrowed_date,due_date,returned_date,status,condition,overdue_fee,damage_fee,total_fee,payment_status,paid_amount,paid_date");
        } catch (IOException e) {
            throw new IllegalStateException("Could not initialize CSV data folder: " + directory.toAbsolutePath(), e);
        }
    }

    private void createIfMissing(String file, String header) throws IOException {
        Path path = directory.resolve(file);
        if (Files.notExists(path)) Files.writeString(path, header + System.lineSeparator(), StandardCharsets.UTF_8);
    }

    synchronized List<List<String>> read(String file) {
        try {
            List<String> lines = Files.readAllLines(directory.resolve(file), StandardCharsets.UTF_8);
            List<List<String>> rows = new ArrayList<>();
            for (int i = 1; i < lines.size(); i++) {
                if (!lines.get(i).isBlank()) rows.add(parseLine(lines.get(i)));
            }
            return rows;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + file, e);
        }
    }

    synchronized void write(String file, String header, List<List<String>> rows) {
        List<String> lines = new ArrayList<>();
        lines.add(header);
        for (List<String> row : rows) lines.add(row.stream().map(CsvStorage::escape).reduce((a, b) -> a + "," + b).orElse(""));
        try {
            Files.write(directory.resolve(file), lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Could not save " + file, e);
        }
    }

    private static String escape(String value) {
        String v = value == null ? "" : value;
        return "\"" + v.replace("\"", "\"\"") + "\"";
    }

    private static List<String> parseLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') { value.append('"'); i++; }
                else quoted = !quoted;
            } else if (c == ',' && !quoted) {
                values.add(value.toString()); value.setLength(0);
            } else value.append(c);
        }
        values.add(value.toString());
        return values;
    }
}
