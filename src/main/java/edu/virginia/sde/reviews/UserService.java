package edu.virginia.sde.reviews;

import javafx.scene.control.Alert.AlertType;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Class created by Krish
 */

public class UserService {

    public User createNewUser(String username, String password) {
        if (validateUser(username, password)) return null;

        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);

            session.persist(user);
            session.getTransaction().commit();

            return user;
        } catch (Exception e) {
            session.getTransaction().rollback();
            return null;
        } finally {
            session.close();
        }
    }

    public User logInUser(String username, String password) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery("FROM User user WHERE " +
                    "user.username = :username AND user.password = :password", User.class);
            query.setParameter("username", username);
            query.setParameter("password", password);
            return query.uniqueResult();
        } catch (Exception e) {
            return null;
        }
    }

    private boolean validateUser(String username, String password) {
        String errorMessage = null;

        if (username.isEmpty()) {
            errorMessage = "The username field is empty. Please choose a username.";
        } else if (isUsernameTaken(username)) {
            errorMessage = "The username '" + username + "' is taken.\nPlease choose a different username.";
        } else if (password.length() < 8) {
            errorMessage = "The password must be at least 8 characters.\nPlease choose a new password.";
        }
        else if(username.contains(" ")){
            errorMessage = "Username cannot contain spaces.\nPlease choose a different username.";
        }

        if (errorMessage != null) {
            Alert alert = new Alert(AlertType.ERROR, "Validation Error", errorMessage);
            alert.display();
            return true;
        }

        return false;
    }

    private boolean isUsernameTaken(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(user) FROM User user WHERE " +
                    "user.username = :username", Long.class);
            query.setParameter("username", username);
            return query.getSingleResult() > 0;
        }
    }

    public User getUser() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(User.class, LoginController.getUserID());
        } catch (Exception e) {
            return null;
        }
    }

}