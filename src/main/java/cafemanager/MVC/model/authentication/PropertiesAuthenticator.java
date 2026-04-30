package MVC.model.authentication;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesAuthenticator extends Authenticator{
    private Properties properties;

    public PropertiesAuthenticator(){
        properties=new Properties();

        try {
            properties.load(new FileInputStream("users.properties"));
        }  catch (FileNotFoundException e) {
         System.out.println("Erreur ! Fichier users.properties non trouvé...");
        } catch (IOException e) {
            System.out.println("Erreur IO !");
        }
    }

    @Override
    protected boolean isLoginExists(String username) {
        return properties.containsKey(username);
    }

    @Override
    protected String getPassword(String username) {
        return properties.getProperty(username);
    }
}
