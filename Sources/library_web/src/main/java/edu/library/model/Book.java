package edu.library.model;

import java.time.LocalDate;

public class Book {
    private final int bookId;
    private String title, author, category;
    private final LocalDate dateCreated;
    private int totalCopies, availableCopies, damagedCopies;

    public Book(int id, String title, String author, String category, int copies) {
        this(id, title, author, category, LocalDate.now(), copies, copies, 0);
    }

    public Book(int id, String title, String author, String category, LocalDate dateCreated,
                int totalCopies, int availableCopies, int damagedCopies) {
        this.bookId = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.dateCreated = dateCreated;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.damagedCopies = damagedCopies;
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
    public void borrowCopy() { if (availableCopies > 0) availableCopies--; }
    public void returnCopy(boolean damaged) { if (damaged) damagedCopies++; else availableCopies++; }
    public void addCopies(int count) { if (count > 0) { totalCopies += count; availableCopies += count; } }
    public void update(String title, String author, String category) { this.title = title; this.author = author; this.category = category; }
    public boolean isAvailable() { return availableCopies > 0; }
    public String getStatus() { return availableCopies > 0 ? "Available" : getBorrowedCopies() > 0 ? "Borrowed" : "Unavailable"; }
}
