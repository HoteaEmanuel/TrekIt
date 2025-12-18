package TestUtils;

import org.hotea.proiectjava.trekit.Utils.Validate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class TestValidate {
    @DisplayName("Test validare email")
    @Test
    void TestValidateEmail()
    {
        String email="manuluhot@gmail.com";
        assertTrue(Validate.isEmailValid(email));
    }
    @DisplayName("Test validare parola")
    @Test
    void TestValidatePassword(){
        String password="ivascueregele, se stie";
        assertTrue(Validate.isPasswordValid(password));
    }
}
