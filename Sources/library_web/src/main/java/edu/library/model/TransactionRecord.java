package edu.library.model;
import java.time.LocalDate;
public class TransactionRecord {
 private final int transactionId; private final LibraryUser user; private final Book book; private final LocalDate borrowedOn;
 private String status="Borrowed"; private LocalDate returnedOn; private int daysLate; private double penalty;
 public TransactionRecord(int id,LibraryUser user,Book book){this.transactionId=id;this.user=user;this.book=book;this.borrowedOn=LocalDate.now();}
 public int getTransactionId(){return transactionId;} public LibraryUser getUser(){return user;} public Book getBook(){return book;}
 public LocalDate getBorrowedOn(){return borrowedOn;} public String getStatus(){return status;} public LocalDate getReturnedOn(){return returnedOn;}
 public int getDaysLate(){return daysLate;} public double getPenalty(){return penalty;}
 public void returned(int late){status="Returned";returnedOn=LocalDate.now();daysLate=late;penalty=late*20.0;}
}
