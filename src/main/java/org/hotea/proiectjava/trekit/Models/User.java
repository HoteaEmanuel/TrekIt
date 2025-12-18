package org.hotea.proiectjava.trekit.Models;
import java.time.LocalDateTime;

/**
 * Entitate
 * Reprezintă un utilizator al aplicației
 * Acesta are prenume, nume, email, parolă, id
 */
public class User {
    private String firstName;
    private String lastName;
    private String password;
    private String email;
    private int id;

    /**
     * Creează un utilizator din datele necesare
     * @param email
     * @param firstName
     * @param lastName
     * @param password
     */
    public User(String email,String firstName, String lastName, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.email = email;
    }
    public User(int id,String email,String firstName, String lastName, String password) {
        this.id=id;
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
    public User(int id)
    {
        this.id=id;
    }
    public int getId(){
        return id;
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

    public void setId(int id)
    {
        this.id=id;
    }

    @Override
    public String toString() {
        return "User{" +
                "id: " + id +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", id=" + id +
                '}';
    }
}
