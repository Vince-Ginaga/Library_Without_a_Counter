package edu.library.features;

/** Catalogue operations kept separate from controller request handling. */
public class BookCatalog {
    public boolean canBeBorrowed(edu.library.model.Book book) {
        return book != null && book.getAvailableCopies() > 0;
    }
    public boolean canAcceptReservation(edu.library.model.Book book) {
        return book != null && book.getAvailableCopies() == 0;
    }
    public String availabilityLabel(edu.library.model.Book book) {
        if (book == null) return "Book not found";
        return book.getAvailableCopies() + " available of " + book.getTotalCopies();
    }
    public int borrowedCopies(edu.library.model.Book book) {
        return book == null ? 0 : book.getBorrowedCopies();
    }
    public int damagedCopies(edu.library.model.Book book) {
        return book == null ? 0 : book.getDamagedCopies();
    }
    public boolean matches(edu.library.model.Book book, String term) {
        if (book == null) return false;
        if (term == null || term.isBlank()) return true;
        String query = term.trim().toLowerCase();
        return book.getTitle().toLowerCase().contains(query)
                || book.getAuthor().toLowerCase().contains(query)
                || book.getCategory().toLowerCase().contains(query);
    }
    public String validateNewBook(String title, String author, String category, int copies) {
        if (title == null || title.isBlank()) return "Book title is required.";
        if (author == null || author.isBlank()) return "Author is required.";
        if (category == null || category.isBlank()) return "Category is required.";
        if (copies < 1) return "At least one copy is required.";
        return "VALID";
    }
    public String formatBookCode(int id) { return String.format("BK-%05d", id); }
    public boolean hasValidId(int id) { return id > 0; }
    public String safeTitle(String title) { return title == null ? "Untitled" : title.trim(); }
}
