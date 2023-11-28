package edu.virginia.sde.reviews;

import jakarta.persistence.PersistenceException;
import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.Query;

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

    public boolean loginUser(String username, String password) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.getTransaction().begin();

            Query<User> query = session.createQuery("FROM User u WHERE u.username = :username AND u.password = :password");
            query.setParameter("username", username);
            query.setParameter("password", password);

            User user = query.uniqueResult();

            session.getTransaction().commit();

            return user != null; // User is logged in if the query returned a user

        } catch (Exception e) {
            if (session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            throw e;
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }

    public boolean isUsernameTaken(String username) {
        session = HibernateUtil.getSessionFactory().openSession();
        try {

            session.getTransaction().begin();

            Query query = session.createQuery("SELECT COUNT(u) FROM User u WHERE u.username = :username");
            query.setParameter("username", username);
            long count = (long) query.getSingleResult();

            session.getTransaction().commit();

            return count > 0;
        } catch (Exception e) {
            if (session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            throw e;
        } finally {
            session.close();
        }
    }

}


