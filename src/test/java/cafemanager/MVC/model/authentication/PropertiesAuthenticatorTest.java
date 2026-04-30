package MVC.model.authentication;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PropertiesAuthenticatorTest {
    @Test
    void authenticateBonLoginBonPassword() {
        PropertiesAuthenticator auth = new PropertiesAuthenticator();

        assertTrue(auth.authenticate("admin", "admin"));
    }

    @Test
    void authenticateMauvaisPassword() {
        PropertiesAuthenticator auth = new PropertiesAuthenticator();

        assertFalse(auth.authenticate("admin", "mauvais"));
    }

    @Test
    void authenticateLoginInconnu() {
        PropertiesAuthenticator auth = new PropertiesAuthenticator();

        assertFalse(auth.authenticate("inconnu", "admin"));
    }
}
