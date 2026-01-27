package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Exceptii.LoginException;
import org.hotea.proiectjava.trekit.Exceptii.SignUpException;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Repository.AuthRepository;
import org.hotea.proiectjava.trekit.Repository.UserRepository;
import org.hotea.proiectjava.trekit.Utils.Validate;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Service pentru autentificare
 * Se ocupa cu logica de business necesara autentificarii
 */
public class AuthService {
    private final AuthRepository authRepository;


    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    /**
     * Creeaza un nou cont folosind datele de autentificare
     * @param email
     * @param firstName
     * @param lastName
     * @param password
     * @throws SignUpException
     */
    public void signUp(String email, String firstName, String lastName, String password) throws SignUpException {
        User userWithSameEmail = UserRepository.getUserByEmail(email);
        if (userWithSameEmail != null)
            throw new SignUpException("User found with this email - Log in instead");
        // Verific daca inputurile sunt valide
        if (!Validate.isEmailValid(email)) {
            throw new SignUpException("Invalid email");
        }
        if (!Validate.isPasswordValid(password)) {
            throw new SignUpException("Password must be ≥8 characters and contain uppercase, lowercase, a number, and a special character (! * #).");
        }
        if (!Validate.isEmailValid(email) || !Validate.isPasswordValid(password) || firstName.trim().length() < 3 || lastName.trim().length() < 2) {
            System.out.println("INVALID");
            throw new SignUpException("Invalid credentials - please check again");
        }

        // Dam hash la parola inainte de a o salva in baza de date
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        System.out.println("IACI" + email + firstName + lastName + hashedPassword);
        User newUser = new User(email, firstName, lastName, hashedPassword);
        int userId = authRepository.createUser(newUser);
        newUser.setId(userId);
        System.out.println("NEW USER: " + newUser);
//        Session.getInstance().setCurrentUser(newUser);
        App.getContext().setCurrentUser(newUser);

    }

    /**
     * Logheaza userul - cu parola si email
     * @param email
     * @param password
     * @throws LoginException
     */
    public void logIn(String email, String password) throws LoginException {
        User user = UserRepository.getUserByEmail(email);
        System.out.println("USER LOGIN : "  + user);
        if (user == null) throw new LoginException("No user found with this email");
        if (!BCrypt.checkpw(password, user.getPassword()))
            throw new LoginException("The passwords dont match");
        System.out.println("LOGIN USER: " + user);
//        Session.getInstance().setCurrentUser(user);
            App.getContext().setCurrentUser(user);
            if(email.equals("admin@test")) App.getContext().getCurrentUser().setIsAdmin();


    }

    /**
     * Delogarea utilizatorului
     */
    public void logOut() {
        User curentUser = App.getContext().getCurrentUser();
        if (curentUser == null)
            throw new IllegalArgumentException("No logged user");
//        Session.getInstance().setCurrentUser(null);
        App.getContext().setCurrentUser(null);
    }
}
