package edu.library.features;

import edu.library.model.Book;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** Owns the catalogue and provides the library operations from the UML diagram. */
public class Library {
    private final String libraryName;
    private final List<Book> bookList;

    public Library(String libraryName) {
        if (libraryName == null || libraryName.isBlank()) {
            throw new IllegalArgumentException("Library name is required.");
        }
        this.libraryName = libraryName.trim();
        this.bookList = new ArrayList<>();
    }

    public String getLibraryName() { return libraryName; }
    public List<Book> getBookList() { return Collections.unmodifiableList(bookList); }

    public void addBook(Book book) {
        if (book == null) throw new IllegalArgumentException("Book is required.");
        if (findBook(book.getBookId()).isPresent()) {
            throw new IllegalArgumentException("Book ID already exists.");
        }
        bookList.add(book);
    }

    public boolean removeBook(int bookId) {
        return bookList.removeIf(book -> book.getBookId() == bookId);
    }

    public Optional<Book> findBook(int bookId) {
        return bookList.stream().filter(book -> book.getBookId() == bookId).findFirst();
    }

    public List<Book> searchBook(String keyword) {
        if (keyword == null || keyword.isBlank()) return new ArrayList<>(bookList);
        String query = keyword.trim().toLowerCase();
        return bookList.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(query)
                        || book.getAuthor().toLowerCase().contains(query)
                        || book.getCategory().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    public List<Book> viewAvailableBooks() {
        return bookList.stream().filter(Book::isAvailable).collect(Collectors.toList());
    }

    public int getTitleCount() { return bookList.size(); }
    public int getTotalCopies() { return bookList.stream().mapToInt(Book::getTotalCopies).sum(); }
    public int getAvailableCopies() { return bookList.stream().mapToInt(Book::getAvailableCopies).sum(); }
}
