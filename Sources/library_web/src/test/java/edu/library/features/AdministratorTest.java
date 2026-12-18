package edu.library.features;

import edu.library.model.LibraryUser;
import edu.library.model.TransactionRecord;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdministratorTest {

    private LibraryUser librarianAccount() {
        return new LibraryUser(10, "Library Staff", "LIB-010",
                "password123", "LIBRARIAN");
    }

    private LibraryUser studentAccount() {
        return new LibraryUser(11, "Alex Student", "STU-011",
                "password123", "STUDENT");
    }

    @Test
    void administratorAcceptsLibrarianAndRejectsStudent() {
        Administrator administrator =
                new Administrator(librarianAccount());

        assertEquals(10, administrator.getAdminId());
        assertEquals("Library Staff", administrator.getName());
        assertEquals("Administrator Dashboard",
                administrator.dashboardLabel());
        assertSame(librarianAccount().getClass(),
                administrator.getAccount().getClass());

        assertThrows(IllegalArgumentException.class,
                () -> new Administrator(studentAccount()));
        assertThrows(IllegalArgumentException.class,
                () -> new Administrator(null));
    }

    @Test
    void administratorCanAddAndRemoveBooks() {
        Administrator administrator =
                new Administrator(librarianAccount());

        List<edu.library.model.Book> books = new ArrayList<>();
        edu.library.model.Book first =
                new edu.library.model.Book(1, "Java", "Author A", "IT", 2);
        edu.library.model.Book second =
                new edu.library.model.Book(2, "Networks", "Author B", "IT", 3);

        administrator.addBook(books, first);
        administrator.addBook(books, second);

        assertEquals(2, books.size());
        assertThrows(IllegalArgumentException.class,
                () -> administrator.addBook(books, first));
        assertThrows(IllegalArgumentException.class,
                () -> administrator.addBook(books, null));
        assertThrows(IllegalArgumentException.class,
                () -> administrator.addBook(null, first));

        assertTrue(administrator.removeBook(books, 1));
        assertFalse(administrator.removeBook(books, 999));
        assertEquals(1, books.size());
    }

    @Test
    void administratorCalculatesTotalAndAvailableCopies() {
        Administrator administrator =
                new Administrator(librarianAccount());

        edu.library.model.Book first =
                new edu.library.model.Book(1, "Java", "Author A", "IT", 2);
        edu.library.model.Book second =
                new edu.library.model.Book(2, "Networks", "Author B", "IT", 3);
        second.borrowCopy();

        List<edu.library.model.Book> books = List.of(first, second);

        assertEquals(5, administrator.totalBookCopies(books));
        assertEquals(4, administrator.availableBookCopies(books));
    }

    @Test
    void administratorSeparatesPendingReturnsAndReturnedHistory() {
        LibraryUser account = studentAccount();
        edu.library.model.Book first =
                new edu.library.model.Book(1, "Java", "Author A", "IT", 1);
        edu.library.model.Book second =
                new edu.library.model.Book(2, "Networks", "Author B", "IT", 1);

        TransactionRecord pending =
                new TransactionRecord(1, account, first,
                        null, null, null, "Pending Inspection",
                        "Not checked", 0, 0, false, null);
        TransactionRecord returned =
                new TransactionRecord(2, account, second,
                        null, null, null, "Returned",
                        "Good", 0, 0, false, null);
        TransactionRecord borrowed =
                new TransactionRecord(3, account, first);

        Administrator administrator =
                new Administrator(librarianAccount());

        assertEquals(List.of(pending),
                administrator.pendingReturns(
                        List.of(pending, returned, borrowed)));
        assertEquals(List.of(returned),
                administrator.returnedHistory(
                        List.of(pending, returned, borrowed)));
    }
}
