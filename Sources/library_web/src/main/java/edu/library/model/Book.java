package edu.library.model;
public class Book {
 private final int bookId; private final String title; private final String genre;
 private boolean available=true; private String reservedBy="";
 public Book(int id,String title,String genre){this.bookId=id;this.title=title;this.genre=genre;}
 public int getBookId(){return bookId;} public String getTitle(){return title;} public String getGenre(){return genre;}
 public boolean isAvailable(){return available;} public void setAvailable(boolean v){available=v;}
 public String getReservedBy(){return reservedBy;} public void setReservedBy(String v){reservedBy=v;}
 public String getStatus(){return !reservedBy.isEmpty()?"Reserved":available?"Available":"Borrowed";}
}
