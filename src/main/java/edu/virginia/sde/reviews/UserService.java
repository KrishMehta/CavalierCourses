package edu.virginia.sde.reviews;

import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Class created by Krish
 */

public class UserService {

    private static Session session;

    public User createNewUser(TextField username, TextField password) {
        // AI Agent: ChatGPT
        // Prompt: How do you display an error in JavaFX?
        if (username.getText().isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR, "Invalid Username",
                    "The username field is empty. Please choose a username.");
            alert.display();
            return null;
        } else if (isUsernameTaken(username.getText())) {
            Alert alert = new Alert(AlertType.ERROR, "Username Taken",
                    "The username '" + username.getText() + "' is taken. Please choose a different username.");
            alert.display();
            return null;
        } else if (password.getLength() < 8) {
            Alert alert = new Alert(AlertType.ERROR, "Invalid Password",
                    "The password must be at least 8 characters. Please choose a new password.");
            alert.display();
            return null;
        } else {
            Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();

            try {
                User user = new User();
                user.setUsername(username.getText());
                user.setPassword(password.getText());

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
    }

    public User logInUser(TextField username, TextField password) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            Query<User> query = session.createQuery("SELECT user FROM User user WHERE " +
                    "user.username = :username AND user.password = :password", User.class);
            query.setParameter("username", username.getText());
            query.setParameter("password", password.getText());
            User user = query.uniqueResult();
            session.getTransaction().commit();
            return user;
        } catch (Exception e) {
            if (session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            throw e;
        }
    }

    private boolean isUsernameTaken(String username) {
        session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Query<Long> query = session.createQuery("SELECT COUNT(user) FROM User user WHERE " +
                    "user.username = :username", Long.class);
            query.setParameter("username", username);
            long count = query.getSingleResult();
            session.getTransaction().commit();
            return count > 0;
        } catch (Exception e) {
            if (session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            throw e;
        }
    }

    public User getUser() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<User> query = session.createQuery("FROM User user WHERE user.id = :id", User.class);
        query.setParameter("id", LoginController.getUserID());
        return query.getSingleResult();
    }

}