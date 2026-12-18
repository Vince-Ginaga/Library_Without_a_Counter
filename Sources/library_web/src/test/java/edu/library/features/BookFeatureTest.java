package edu.library.features;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookFeatureTest {

    private final Book catalogue = new Book();

    private edu.library.model.Book sampleBook(int copies) {
        return new edu.library.model.Book(
                1, "Java Programming", "John Author", "IT", copies);
    }

    @Test
    void bookFeatureChecksAvailabilityAcrossDifferentBookStates() {
        edu.library.model.Book available = sampleBook(2);
        edu.library.model.Book unavailable = sampleBook(0);

        assertTrue(catalogue.canBeBorrowed(available));
        assertFalse(catalogue.canBeBorrowed(unavailable));
        assertFalse(catalogue.canBeBorrowed(null));

        assertFalse(catalogue.canAcceptReservation(available));
        assertTrue(catalogue.canAcceptReservation(unavailable));
        assertEquals("2 available of 2", catalogue.availabilityLabel(available));
        assertEquals("Book not found", catalogue.availabilityLabel(null));
    }

    @Test
    void bookFeatureSearchesAndFormatsBookInformation() {
        edu.library.model.Book book = sampleBook(2);

        assertTrue(catalogue.matches(book, "java"));
        assertTrue(catalogue.matches(book, "author"));
        assertTrue(catalogue.matches(book, "IT"));
        assertFalse(catalogue.matches(book, "history"));
        assertTrue(catalogue.matches(book, " "));
        assertFalse(catalogue.matches(null, "java"));

        assertEquals("BK-00042", catalogue.formatBookCode(42));
        assertTrue(catalogue.hasValidId(1));
        assertFalse(catalogue.hasValidId(0));
        assertEquals("Java", catalogue.safeTitle(" Java "));
        assertEquals("Untitled", catalogue.safeTitle(null));
    }

    @Test
    void bookFeatureValidatesNewBookDetails() {
        assertEquals("VALID",
                catalogue.validateNewBook("Java", "Author", "IT", 2));
        assertEquals("Book title is required.",
                catalogue.validateNewBook(" ", "Author", "IT", 2));
        assertEquals("Author is required.",
                catalogue.validateNewBook("Java", "", "IT", 2));
        assertEquals("Category is required.",
                catalogue.validateNewBook("Java", "Author", " ", 2));
        assertEquals("At least one copy is required.",
                catalogue.validateNewBook("Java", "Author", "IT", 0));
    }
}
