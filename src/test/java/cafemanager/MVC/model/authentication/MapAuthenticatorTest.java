package MVC.model.authentication;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapAuthenticatorTest {
    @Test
    void loginExiste() {
        MapAuthenticator auth = new MapAuthenticator();

        assertTrue(auth.isLoginExists("admin"));
    }

    @Test
    void getPassword() {
        MapAuthenticator auth = new MapAuthenticator();

        assertEquals("admin", auth.getPassword("admin"));
    }

    @Test
    void authenticateBonLoginBonPassword() {
        MapAuthenticator auth = new MapAuthenticator();

        assertTrue(auth.authenticate("admin", "admin"));
    }

    @Test
    void authenticateMauvaisPassword() {
        MapAuthenticator auth = new MapAuthenticator();

        assertFalse(auth.authenticate("admin", "test"));
    }

    @Test
    void authenticateLoginInconnu() {
        MapAuthenticator auth = new MapAuthenticator();

        assertFalse(auth.authenticate("inconnu", "admin"));
    }

}
