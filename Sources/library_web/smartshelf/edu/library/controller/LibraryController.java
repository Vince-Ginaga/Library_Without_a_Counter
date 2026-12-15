package edu.library.controller;

import edu.library.model.Book;
import edu.library.model.LibraryUser;
import edu.library.model.TransactionRecord;
import edu.library.service.LibraryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Controller
public class LibraryController {
    private final LibraryService service;

    public LibraryController(LibraryService service) { this.service = service; }
    private LibraryUser current(HttpSession session) { return (LibraryUser) session.getAttribute("user"); }
    private String encoded(String message) {
        return URLEncoder.encode(message, StandardCharsets.UTF_8);
    }

    @GetMapping("/")
    public String home(HttpSession session) {
        return current(session) == null ? "redirect:/login" : "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String role, @RequestParam String userId,
                        @RequestParam String password, HttpSession session, Model model) {
        LibraryUser user = service.login(userId, password, role);
        if (user == null) {
            model.addAttribute("error", "Incorrect ID, password, or account type.");
            return "login";
        }
        session.setAttribute("user", user);
        return "redirect:/dashboard";
    }

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String role, @RequestParam String userId,
                           @RequestParam String name, @RequestParam String password, Model model) {
        String result = service.register(role, userId, name, password);
        model.addAttribute(result.startsWith("Account created") ? "success" : "error", result);
        return result.startsWith("Account created") ? "login" : "register";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) { session.invalidate(); return "redirect:/login"; }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        if (user.isLibrarian()) {
            model.addAttribute("totalTitles", service.getBooks().size());
            model.addAttribute("totalCopies", service.totalCopies());
            model.addAttribute("available", service.availableCopies());
            model.addAttribute("borrowed", service.borrowedCopies());
            model.addAttribute("pending", service.getPendingReturns());
            model.addAttribute("returnedHistory", service.getReturnedHistory());
            model.addAttribute("books", service.getBooks());
            return "librarian";
        }
        model.addAttribute("totalBooks", service.getBooks().size());
        model.addAttribute("available", service.availableCopies());
        model.addAttribute("borrowed", service.countBorrowed(user));
        model.addAttribute("returned", service.countReturned(user));
        model.addAttribute("recent", service.getHistory(user));
        return "dashboard";
    }

    @GetMapping("/books")
    public String books(@RequestParam(required = false) String q,
                        @RequestParam(required = false) String category,
                        @RequestParam(required = false) String status,
                        HttpSession session, Model model) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("books", service.search(q, category, status));
        model.addAttribute("categories", service.getCategories());
        model.addAttribute("q", q);
        model.addAttribute("category", category);
        model.addAttribute("status", status);
        model.addAttribute("borrowedBooks", service.getCurrentlyBorrowedBooks());
        model.addAttribute("myReservations", service.getReservations(user));
        return "books";
    }

    @PostMapping("/books/{id}/reserve")
    public String reserve(@PathVariable int id, HttpSession session) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        if (user.isLibrarian()) return "redirect:/dashboard";
        return "redirect:/books?notice=" + encoded(service.reserve(user, id));
    }

    @GetMapping("/books/{id}")
    public String details(@PathVariable int id, HttpSession session, Model model) {
        if (current(session) == null) return "redirect:/login";
        Book book = service.findBook(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("user", current(session));
        model.addAttribute("book", book);
        return "book-details";
    }

    @PostMapping("/books/{id}/borrow")
    public String borrow(@PathVariable int id, HttpSession session) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        if (user.isLibrarian()) return "redirect:/dashboard";
        String result = service.borrow(user, id);
        if (result.equals("Borrowing successful.")) {
            var history = service.getHistory(user);
            TransactionRecord latest = history.get(history.size() - 1);
            return "redirect:/ticket/" + latest.getTransactionId();
        }
        return "redirect:/books?notice=" + encoded(result);
    }

    @GetMapping("/ticket/{id}")
    public String ticket(@PathVariable int id, HttpSession session, Model model) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        TransactionRecord record = service.getHistory(user).stream()
            .filter(item -> item.getTransactionId() == id).findFirst().orElse(null);
        if (record == null) return "redirect:/history";
        model.addAttribute("user", user);
        model.addAttribute("record", record);
        return "ticket";
    }

    @PostMapping("/fees/{id}/pay")
    public String payFee(@PathVariable int id, HttpSession session) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        if (user.isLibrarian()) return "redirect:/dashboard";
        return "redirect:/history?notice=" + encoded(service.payFee(user, id));
    }

    @GetMapping("/history")
    public String history(HttpSession session, Model model) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("history", service.getHistory(user));
        return "history";
    }

    @PostMapping("/return")
    public String returnBook(@RequestParam int transactionId, HttpSession session) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        service.requestReturn(user, transactionId);
        return "redirect:/history?notice=Return+request+sent+for+inspection";
    }

    @GetMapping("/librarian/books/new")
    public String newBook(HttpSession session, Model model) {
        LibraryUser user = current(session);
        if (user == null || !user.isLibrarian()) return "redirect:/login";
        model.addAttribute("user", user);
        return "add-book";
    }

    @PostMapping("/librarian/books")
    public String addBook(@RequestParam String title, @RequestParam String author,
                          @RequestParam String category, @RequestParam int copies, HttpSession session) {
        if (current(session) == null || !current(session).isLibrarian()) return "redirect:/login";
        return "redirect:/dashboard?notice=" + encoded(service.addBook(title, author, category, copies));
    }

    @PostMapping("/librarian/books/{id}/copies")
    public String addCopies(@PathVariable int id, @RequestParam int copies, HttpSession session) {
        if (current(session) == null || !current(session).isLibrarian()) return "redirect:/login";
        return "redirect:/dashboard?notice=" + encoded(service.addCopies(id, copies));
    }

    @PostMapping("/librarian/returns/{id}/inspect")
    public String inspect(@PathVariable int id, @RequestParam boolean damaged, HttpSession session) {
        if (current(session) == null || !current(session).isLibrarian()) return "redirect:/login";
        service.inspect(id, damaged);
        return "redirect:/dashboard?notice=Return+inspection+saved";
    }

    @GetMapping("/report")
    public String report(HttpSession session, Model model) {
        LibraryUser user = current(session);
        if (user == null) return "redirect:/login";
        if (user.isLibrarian()) return "redirect:/dashboard";
        model.addAttribute("user", user);
        model.addAttribute("borrowed", service.countBorrowed(user));
        model.addAttribute("returned", service.countReturned(user));
        model.addAttribute("history", service.getHistory(user));
        return "report";
    }
}
