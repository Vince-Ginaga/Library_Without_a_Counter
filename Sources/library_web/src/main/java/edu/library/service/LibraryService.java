package edu.library.service;
import edu.library.model.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
@Service
public class LibraryService {
 private final List<Book> books=new ArrayList<>(); private final List<LibraryUser> users=new ArrayList<>();
 private final List<TransactionRecord> history=new ArrayList<>();
 private final AtomicInteger userIds=new AtomicInteger(1), transactionIds=new AtomicInteger(1);
 public LibraryService(){ seed(); }
 private void seed(){
 String[][] rows={
 {"Introduction to Programming","Programming Fundamentals"},{"Programming Logic and Design","Programming Fundamentals"},{"Computer Programming Fundamentals","Programming Fundamentals"},{"Starting Out with Programming Logic and Design","Programming Fundamentals"},{"Think Like a Programmer","Programming Fundamentals"},
 {"Java Programming","Java Programming"},{"Head First Java","Java Programming"},{"Effective Java","Java Programming"},{"Java: The Complete Reference","Java Programming"},{"Core Java Volume I","Java Programming"},
 {"Python Crash Course","Python Programming"},{"Automate the Boring Stuff with Python","Python Programming"},{"Learning Python","Python Programming"},{"Think Python","Python Programming"},{"Python for Data Analysis","Python Programming"},
 {"The C Programming Language","C and C++ Programming"},{"C Programming: A Modern Approach","C and C++ Programming"},{"C++ Primer","C and C++ Programming"},{"Programming: Principles and Practice Using C++","C and C++ Programming"},{"Effective Modern C++","C and C++ Programming"},
 {"HTML and CSS: Design and Build Websites","Web Development"},{"Learning Web Design","Web Development"},{"JavaScript and JQuery","Web Development"},{"Eloquent JavaScript","Web Development"},{"PHP and MySQL Web Development","Web Development"},
 {"Introduction to Algorithms","Data Structures and Algorithms"},{"Data Structures and Algorithms in Java","Data Structures and Algorithms"},{"Grokking Algorithms","Data Structures and Algorithms"},{"Algorithms","Data Structures and Algorithms"},{"The Algorithm Design Manual","Data Structures and Algorithms"},
 {"Head First Object-Oriented Analysis and Design","Object-Oriented Programming"},{"Object-Oriented Programming in C++","Object-Oriented Programming"},{"Applying UML and Patterns","Object-Oriented Programming"},{"Design Patterns","Object-Oriented Programming"},{"Object-Oriented Software Engineering","Object-Oriented Programming"},
 {"Clean Code","Software Engineering"},{"The Pragmatic Programmer","Software Engineering"},{"Code Complete","Software Engineering"},{"Software Engineering","Software Engineering"},{"Refactoring","Software Engineering"},
 {"Android Programming: The Big Nerd Ranch Guide","Mobile App Development"},{"Head First Android Development","Mobile App Development"},{"iOS Programming: The Big Nerd Ranch Guide","Mobile App Development"},{"Kotlin Programming: The Big Nerd Ranch Guide","Mobile App Development"},{"Flutter for Beginners","Mobile App Development"},
 {"Artificial Intelligence: A Modern Approach","Artificial Intelligence and Machine Learning"},{"Hands-On Machine Learning with Scikit-Learn, Keras, and TensorFlow","Artificial Intelligence and Machine Learning"},{"Deep Learning","Artificial Intelligence and Machine Learning"},{"Machine Learning for Beginners","Artificial Intelligence and Machine Learning"},{"Python Machine Learning","Artificial Intelligence and Machine Learning"}};
 for(int i=0;i<rows.length;i++) books.add(new Book(i+1,rows[i][0],rows[i][1]));
 }
 public List<Book> getBooks(){return books;}
 public List<Book> search(String q,String genre,String status){return books.stream().filter(b->q==null||q.isBlank()||b.getTitle().toLowerCase().contains(q.toLowerCase())||b.getGenre().toLowerCase().contains(q.toLowerCase())).filter(b->genre==null||genre.isBlank()||b.getGenre().equals(genre)).filter(b->status==null||status.isBlank()||b.getStatus().equals(status)).collect(Collectors.toList());}
 public List<String> getGenres(){return books.stream().map(Book::getGenre).distinct().sorted().toList();}
 public synchronized String register(String name,String username,String password){
 if(name==null||name.isBlank()||username==null||username.isBlank()||password==null||password.isBlank())return "All fields are required.";
 if(users.stream().anyMatch(u->u.getUsername().equalsIgnoreCase(username.trim())))return "Username already exists.";
 users.add(new LibraryUser(userIds.getAndIncrement(),name.trim(),username.trim(),password)); return "Registration successful. You can now log in.";
 }
 public LibraryUser login(String username,String password){return users.stream().filter(u->u.getUsername().equalsIgnoreCase(username==null?"":username.trim())&&u.passwordMatches(password==null?"":password)).findFirst().orElse(null);}
 public synchronized String borrow(LibraryUser user,int id){
 Book b=find(id); if(b==null)return "Book not found."; if(!b.isAvailable())return "This book is not available.";
 if(!b.getReservedBy().isEmpty()&&!b.getReservedBy().equals(user.getUsername()))return "This book is reserved by another user.";
 b.setAvailable(false);b.setReservedBy("");history.add(new TransactionRecord(transactionIds.getAndIncrement(),user,b));return "Book borrowed successfully.";
 }
 public synchronized String reserve(LibraryUser user,int id){
 Book b=find(id);if(b==null)return "Book not found.";if(b.isAvailable())return "This book is available. You can borrow it instead of reserving.";
 if(!b.getReservedBy().isEmpty())return "This book already has a reservation.";b.setReservedBy(user.getUsername());return "Book reserved successfully.";
 }
 public synchronized String returnBook(LibraryUser user,int transactionId,int daysLate){
 if(daysLate<0)return "Days late cannot be negative.";
 TransactionRecord r=history.stream().filter(t->t.getTransactionId()==transactionId&&t.getUser().getUserId()==user.getUserId()&&t.getStatus().equals("Borrowed")).findFirst().orElse(null);
 if(r==null)return "Active transaction not found.";r.returned(daysLate);r.getBook().setAvailable(true);return "Book returned. Penalty: ₱"+String.format("%.2f",r.getPenalty());
 }
 public List<TransactionRecord> getHistory(LibraryUser user){return history.stream().filter(t->t.getUser().getUserId()==user.getUserId()).toList();}
 public long countBorrowed(LibraryUser u){return getHistory(u).stream().filter(t->t.getStatus().equals("Borrowed")).count();}
 public long countReturned(LibraryUser u){return getHistory(u).stream().filter(t->t.getStatus().equals("Returned")).count();}
 private Book find(int id){return books.stream().filter(b->b.getBookId()==id).findFirst().orElse(null);}
}
