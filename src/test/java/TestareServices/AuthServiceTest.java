package TestareServices;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Exceptii.LoginException;
import org.hotea.proiectjava.trekit.Exceptii.SignUpException;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Repository.AuthRepository;
import org.hotea.proiectjava.trekit.Repository.UserRepository;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthServiceTest {
    @DisplayName("Test Create user")
    @Test
    void TestareCreateAccountAuth(){
        Context context=new Context();
        AuthRepository authRepository=new AuthRepository();
        AuthService authService=new AuthService(authRepository);
        App.setContext(context);
        try {

            authService.signUp("Testing@gmail.com", "Test", "User", "1234");
            User user= UserRepository.getUserByEmail("Testing@gmail.com");
            assertEquals(true,user!=null);
        }
        catch (SignUpException signUpException)
        {
            signUpException.printStackTrace();
        }
    }
    @DisplayName("Test Login User")
    @Test
    void TestLoginUser(){
        Context context=new Context();
        AuthRepository authRepository=new AuthRepository();
        AuthService authService=new AuthService(authRepository);
        App.setContext(context);
        try {

            authService.logIn("Testing@gmail.com", "1234");
            User user = App.getContext().getCurrentUser();
            assertEquals("Testing@gmail.com",user.getEmail());
        }
        catch (LoginException loginException)
        {
            loginException.printStackTrace();
        }
    }
}
