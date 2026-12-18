package edu.library.features;

import edu.library.model.LibraryUser;
import edu.library.model.ReservationRecord;
import edu.library.model.TransactionRecord;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private LibraryUser studentAccount() {
        return new LibraryUser(1, "Alex Student", "STU-001",
                "password123", "STUDENT");
    }

    private LibraryUser anotherStudentAccount() {
        return new LibraryUser(2, "Jamie Student", "STU-002",
                "password123", "STUDENT");
    }

    private LibraryUser librarianAccount() {
        return new LibraryUser(3, "Library Staff", "LIB-001",
                "password123", "LIBRARIAN");
    }

    @Test
    void studentUsesInheritedUserOperationsAndStudentPermissions() {
        Student student = new Student(studentAccount());
        User userView = student;

        assertEquals(1, userView.getUserId());
        assertEquals("Alex Student", userView.getName());
        assertEquals("STU-001", userView.getUsername());

        assertTrue(userView.isValid(studentAccount()));
        assertTrue(userView.isStudent(studentAccount()));
        assertFalse(userView.isLibrarian(studentAccount()));
        assertTrue(userView.canBorrowBooks(studentAccount()));
        assertFalse(userView.canManageBooks(studentAccount()));
        assertTrue(userView.canPayFees(studentAccount()));
        assertEquals("Student", userView.roleLabel(studentAccount()));
        assertEquals("Alex Student (STU-001)",
                userView.profileSummary(studentAccount()));
        assertEquals(1, student.getStudentId());
        assertEquals("STU-001", student.getStudentCode());
    }

    @Test
    void studentConstructorRejectsLibrarianAccount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(librarianAccount()));
        assertThrows(IllegalArgumentException.class,
                () -> new Student(null));
    }

    @Test
    void studentHistoryOnlyShowsTransactionsBelongingToThatStudent() {
        LibraryUser ownAccount = studentAccount();
        LibraryUser otherAccount = anotherStudentAccount();

        edu.library.model.Book ownBook =
                new edu.library.model.Book(10, "Java Basics", "A. Author", "IT", 2);
        edu.library.model.Book otherBook =
                new edu.library.model.Book(11, "Networking", "B. Author", "IT", 2);

        TransactionRecord ownRecord =
                new TransactionRecord(100, ownAccount, ownBook);
        TransactionRecord otherRecord =
                new TransactionRecord(101, otherAccount, otherBook);

        List<TransactionRecord> history =
                new Student(ownAccount).viewBorrowingHistory(
                        List.of(ownRecord, otherRecord));

        assertEquals(1, history.size());
        assertSame(ownRecord, history.get(0));
    }

    @Test
    void studentActiveBorrowingsIncludeBorrowedAndPendingInspectionOnly() {
        LibraryUser account = studentAccount();

        edu.library.model.Book borrowedBook =
                new edu.library.model.Book(20, "OOP", "C. Author", "IT", 1);
        edu.library.model.Book pendingBook =
                new edu.library.model.Book(21, "Databases", "D. Author", "IT", 1);
        edu.library.model.Book returnedBook =
                new edu.library.model.Book(22, "Networks", "E. Author", "IT", 1);

        TransactionRecord borrowed =
                new TransactionRecord(200, account, borrowedBook);
        TransactionRecord pending =
                new TransactionRecord(201, account, pendingBook,
                        null, null, null, "Pending Inspection",
                        "Not checked", 0, 0, false, null);
        TransactionRecord returned =
                new TransactionRecord(202, account, returnedBook,
                        null, null, null, "Returned",
                        "Good", 0, 0, false, null);

        Student student = new Student(account);
        List<TransactionRecord> active =
                student.getActiveBorrowings(List.of(borrowed, pending, returned));

        assertEquals(2, active.size());
        assertTrue(active.contains(borrowed));
        assertTrue(active.contains(pending));
        assertFalse(active.contains(returned));
        assertTrue(student.canBorrowMore(List.of(borrowed), 3));
        assertFalse(student.canBorrowMore(List.of(borrowed, pending), 2));
        assertTrue(student.alreadyHasBook(List.of(borrowed), 20));
        assertFalse(student.alreadyHasBook(List.of(borrowed), 999));
        assertEquals("Student Dashboard", student.dashboardLabel());
    }

    @Test
    void studentCanViewOnlyOwnReservationsAndUnpaidPenalties() {
        LibraryUser ownAccount = studentAccount();
        LibraryUser otherAccount = anotherStudentAccount();

        edu.library.model.Book ownBook =
                new edu.library.model.Book(30, "Algorithms", "F. Author", "IT", 1);
        edu.library.model.Book otherBook =
                new edu.library.model.Book(31, "Operating Systems", "G. Author", "IT", 1);

        ReservationRecord ownReservation =
                new ReservationRecord(300, ownAccount, ownBook);
        ReservationRecord otherReservation =
                new ReservationRecord(301, otherAccount, otherBook);

        TransactionRecord unpaid =
                new TransactionRecord(302, ownAccount, ownBook,
                        null, null, null, "Returned",
                        "Damaged", 20, 50, false, null);
        TransactionRecord paid =
                new TransactionRecord(303, ownAccount, otherBook,
                        null, null, null, "Returned",
                        "Good", 20, 0, true, null);
        TransactionRecord anotherStudentUnpaid =
                new TransactionRecord(304, otherAccount, otherBook,
                        null, null, null, "Returned",
                        "Damaged", 0, 50, false, null);

        Student student = new Student(ownAccount);

        assertEquals(List.of(ownReservation),
                student.viewReservations(
                        List.of(ownReservation, otherReservation)));
        assertEquals(List.of(unpaid),
                student.viewUnpaidPenalties(
                        List.of(unpaid, paid, anotherStudentUnpaid)));
    }
}
