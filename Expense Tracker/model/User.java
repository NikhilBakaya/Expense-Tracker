package model;

public class User {
    public int id;
    public String name;
    public String email;
    public String password;
    public String currency;
    
    public User(int id, String name, String email, String currency) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.currency = currency;
    }
}