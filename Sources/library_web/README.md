# Library Without a Counter - Spring Boot Web UI

A simple Spring Boot and Thymeleaf web interface for the library project.

## Run the application

Open PowerShell in this `library_web` folder (the folder that contains `pom.xml`) and run:

```powershell
mvn spring-boot:run
```

Then open http://localhost:8080.

## Current features

- Separate student and librarian registration and sign-in.
- Student dashboard and librarian dashboard.
- Catalogue with 50 sample books across 10 categories.
- Search by title, author, or category; filter by category and availability.
- Book details: book ID, author, category, catalogue creation date, total copies, available copies, borrowed copies, and damaged copies.
- Each sample title starts with two or three copies.
- Borrowing reduces available copies and creates a ticket with student and book details, borrowed date, and due date.
- Students can request a return after a confirmation prompt.
- Return requests wait for librarian inspection. Librarians mark a copy as good or damaged.
- Librarians can add books and add more copies.
- Sample late-return penalty: PHP 20 per day.

## Notes and limitations

- This version uses in-memory sample data. Accounts, borrowing records, and inventory reset when the application stops. CSV storage has not been connected yet because the team's CSV database has not been supplied.
- The sample catalogue has 50 titles across History, Science, Mathematics, Programming and IT, Communication, Literature, Arts and Culture, Business and Economics, Education, and General Knowledge.
- The sample borrowing period is seven days and the sample late fee is PHP 20 per day. These are starter rules and can be changed to match the library's actual policy.
- Librarian sign-up is available for this prototype. For a real deployment, librarian accounts should be approved or created by an authorized administrator.
- The project uses Java 17 or later and Spring Boot 3.4.2.
