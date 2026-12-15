package edu.library.model;

import java.time.LocalDate;

public class Book {
    private final int bookId;
    private String title;
    private String author;
    private String category;
    private final LocalDate dateCreated;
    private int totalCopies;
    private int availableCopies;
    private int damagedCopies;

    public Book(int id, String title, String author, String category, int copies) {
        if (id < 1 || copies < 1) throw new IllegalArgumentException("Invalid book ID or copies.");
        this.bookId = id;
        this.title = requireText(title, "Title");
        this.author = requireText(author, "Author");
        this.category = requireText(category, "Category");
        this.totalCopies = copies;
        this.availableCopies = copies;
        this.dateCreated = LocalDate.now();
    }

    public Book(int id, String title, String author, String category, LocalDate dateCreated,
                int totalCopies, int availableCopies, int damagedCopies) {
        if (id < 1 || totalCopies < 0 || availableCopies < 0 || damagedCopies < 0
                || availableCopies + damagedCopies > totalCopies) {
            throw new IllegalArgumentException("Invalid saved book data.");
        }
        this.bookId = id;
        this.title = requireText(title, "Title");
        this.author = requireText(author, "Author");
        this.category = requireText(category, "Category");
        this.dateCreated = dateCreated == null ? LocalDate.now() : dateCreated;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.damagedCopies = damagedCopies;
    }

    private String requireText(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " is required.");
        return value.trim();
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getGenre() { return category; }
    public LocalDate getDateCreated() { return dateCreated; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public int getBorrowedCopies() { return totalCopies - damagedCopies - availableCopies; }
    public int getDamagedCopies() { return damagedCopies; }
    public boolean isAvailable() { return availableCopies > 0; }

    public String getStatus() {
        if (availableCopies > 0) return "Available";
        if (getBorrowedCopies() > 0) return "Borrowed";
        return "Unavailable";
    }

    public void borrowCopy() {
        if (!isAvailable()) throw new IllegalStateException("No available copies.");
        availableCopies--;
    }

    public void returnCopy(boolean damaged) {
        if (damaged) damagedCopies++;
        else availableCopies++;
    }

    public void addCopies(int count) {
        if (count < 1) throw new IllegalArgumentException("Copies must be positive.");
        totalCopies += count;
        availableCopies += count;
    }

    public void update(String title, String author, String category) {
        this.title = requireText(title, "Title");
        this.author = requireText(author, "Author");
        this.category = requireText(category, "Category");
    }
}
