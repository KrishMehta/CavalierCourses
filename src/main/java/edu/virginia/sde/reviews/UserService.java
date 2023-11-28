package edu.virginia.sde.reviews;

import jakarta.persistence.PersistenceException;
import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Class created by Krish
 */

public class UserService {

    private static Session session;

    public void createNewUser(TextField username, TextField password) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            User user = new User();
            user.setUsername(username.getText());
            user.setPassword(password.getText());

            session.persist(user);
            session.getTransaction().commit();

            System.out.println(user);
        } catch (PersistenceException e) {
            if (e.getCause() instanceof ConstraintViolationException) {
                // Handle unique constraint violation
                System.out.println("Username must be unique.");
            } else {
                // Handle other persistence exceptions
                e.printStackTrace();
            }
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}


