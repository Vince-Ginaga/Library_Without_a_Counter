package edu.library.controller;
import edu.library.model.LibraryUser;
import edu.library.service.LibraryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class LibraryController {
 private final LibraryService service;
 public LibraryController(LibraryService service){this.service=service;}
 private LibraryUser current(HttpSession s){return (LibraryUser)s.getAttribute("user");}
 @GetMapping("/") public String home(HttpSession s){return current(s)==null?"redirect:/login":"redirect:/dashboard";}
 @GetMapping("/login") public String loginPage(HttpSession s){return current(s)==null?"login":"redirect:/dashboard";}
 @PostMapping("/login") public String login(@RequestParam String username,@RequestParam String password,HttpSession s,Model m){
 LibraryUser u=service.login(username,password);if(u==null){m.addAttribute("error","Invalid username or password.");return "login";}s.setAttribute("user",u);return "redirect:/dashboard";
 }
 @GetMapping("/register") public String registerPage(){return "register";}
 @PostMapping("/register") public String register(@RequestParam String name,@RequestParam String username,@RequestParam String password,Model m){
 String result=service.register(name,username,password);if(result.startsWith("Registration successful")){m.addAttribute("success",result);return "login";}m.addAttribute("error",result);return "register";
 }
 @GetMapping("/logout") public String logout(HttpSession s){s.invalidate();return "redirect:/login";}
 @GetMapping("/dashboard") public String dashboard(HttpSession s,Model m){LibraryUser u=current(s);if(u==null)return "redirect:/login";
 m.addAttribute("user",u);m.addAttribute("totalBooks",service.getBooks().size());m.addAttribute("available",service.getBooks().stream().filter(b->b.isAvailable()&&b.getReservedBy().isEmpty()).count());m.addAttribute("borrowed",service.countBorrowed(u));m.addAttribute("returned",service.countReturned(u));m.addAttribute("recent",service.getHistory(u));return "dashboard";}
 @GetMapping("/books") public String books(@RequestParam(required=false) String q,@RequestParam(required=false) String genre,@RequestParam(required=false) String status,HttpSession s,Model m){
 if(current(s)==null)return "redirect:/login";m.addAttribute("books",service.search(q,genre,status));m.addAttribute("genres",service.getGenres());m.addAttribute("q",q);m.addAttribute("genre",genre);m.addAttribute("status",status);m.addAttribute("user",current(s));return "books";}
 @PostMapping("/books/{id}/borrow") public String borrow(@PathVariable int id,HttpSession s,Model m){LibraryUser u=current(s);if(u==null)return "redirect:/login";m.addAttribute("message",service.borrow(u,id));return "redirect:/books?notice="+java.net.URLEncoder.encode((String)m.getAttribute("message"),java.nio.charset.StandardCharsets.UTF_8);}
 @PostMapping("/books/{id}/reserve") public String reserve(@PathVariable int id,HttpSession s){LibraryUser u=current(s);if(u==null)return "redirect:/login";String msg=service.reserve(u,id);return "redirect:/books?notice="+java.net.URLEncoder.encode(msg,java.nio.charset.StandardCharsets.UTF_8);}
 @GetMapping("/history") public String history(HttpSession s,Model m){LibraryUser u=current(s);if(u==null)return "redirect:/login";m.addAttribute("user",u);m.addAttribute("history",service.getHistory(u));return "history";}
 @PostMapping("/return") public String returnBook(@RequestParam int transactionId,@RequestParam int daysLate,HttpSession s){LibraryUser u=current(s);if(u==null)return "redirect:/login";String msg=service.returnBook(u,transactionId,daysLate);return "redirect:/history?notice="+java.net.URLEncoder.encode(msg,java.nio.charset.StandardCharsets.UTF_8);}
 @GetMapping("/report") public String report(HttpSession s,Model m){LibraryUser u=current(s);if(u==null)return "redirect:/login";m.addAttribute("user",u);m.addAttribute("borrowed",service.countBorrowed(u));m.addAttribute("returned",service.countReturned(u));m.addAttribute("history",service.getHistory(u));return "report";}
}
