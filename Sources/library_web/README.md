# Library Without a Counter — Spring Boot Web UI

This is a separate Spring Boot web application for the Java library program.

## Project structure

- `src/` — Spring Boot application, web controllers, temporary service layer, Thymeleaf pages, and CSS.
- `program-source/` — the Java files copied from the `drive-download-20261213T142745Z-1-001(1).zip` you provided. These are preserved separately as the supplied console-program source.
- `pom.xml` — Maven dependencies and Spring Boot build configuration.

The older `Library_Without_a_Counter-main.zip` source tree was not used as the program implementation. The web UI is based on the newer `drive-download` program's book, user, borrow, reserve, return, history, and penalty behavior.

## Run it

Requirements: JDK 17 or newer and Maven.

1. Extract this ZIP.
2. Open the `Library_Web_UI` folder in VS Code or IntelliJ.
3. Run in a terminal:

   ```bash
   mvn spring-boot:run
   ```

4. Open `http://localhost:8080`.
5. Register an account, sign in, and use the dashboard.

## Current status / important

- The UI and web routes are connected to a temporary in-memory Java service.
- It starts with the same 50 programming-book titles listed in the supplied `App.java`.
- Register/login, search/filter, borrow, reserve, return, history, and personal report work while the server is running.
- Data is currently kept in memory. Restarting the app resets accounts, borrowed/reserved states, and transaction history.
- No CSV file was supplied yet, so CSV persistence is intentionally not implemented. When you send the CSV, we can map its actual columns and connect loading/saving without guessing its format.
- The current supplied console classes are preserved in `program-source/`; the Spring Boot web layer has its own packaged classes so the default-package console code does not cause Java package/import conflicts.

## Current program rules reflected

- 50 programming titles are initialized from the supplied `App.java`.
- A book can be borrowed if available.
- A borrowed book can be reserved if it has no existing reservation.
- Returning a book asks for days late.
- Penalty calculation is ₱20.00 per late day, following the supplied `Penalty.java`.

## Notes for the next update

When you send the CSV database, we should check its headers and sample rows first, then implement a CSV repository for books, users, and transaction/history data. We can then decide whether the web app should share the exact existing program classes or migrate the common logic into one service layer.
