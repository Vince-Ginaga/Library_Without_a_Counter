package edu.library.model;
public class LibraryUser {
 private final int userId; private final String name,username,password;
 public LibraryUser(int id,String name,String username,String password){this.userId=id;this.name=name;this.username=username;this.password=password;}
 public int getUserId(){return userId;} public String getName(){return name;} public String getUsername(){return username;}
 public boolean passwordMatches(String value){return password.equals(value);}
}
