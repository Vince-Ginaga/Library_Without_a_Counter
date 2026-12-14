package edu.library.model;
public class LibraryUser {
 private final int userId; private final String name,username,password,role;
 public LibraryUser(int id,String name,String username,String password,String role){this.userId=id;this.name=name;this.username=username;this.password=password;this.role=role;}
 public int getUserId(){return userId;} public String getName(){return name;} public String getUsername(){return username;} public String getRole(){return role;} public boolean isLibrarian(){return "LIBRARIAN".equals(role);} public boolean passwordMatches(String value){return password.equals(value);}
}
