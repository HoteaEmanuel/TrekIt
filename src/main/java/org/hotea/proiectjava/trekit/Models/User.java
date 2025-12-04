package org.hotea.proiectjava.trekit.Models;
import java.time.LocalDateTime;
public class User {
    private String firstName;
    private String lastName;
    private String password;
    private String email;
    private LocalDateTime createdAt;
    public User(String email,String firstName, String lastName, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.email = email;
    }
    public User(String email,String firstName,String lastName)
    {
        this.email=email;
        this.firstName=firstName;
        this.lastName=lastName;
    }
    public User(String email,String password)
    {
        this.email=email;
        this.password=password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + ' ' + lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
