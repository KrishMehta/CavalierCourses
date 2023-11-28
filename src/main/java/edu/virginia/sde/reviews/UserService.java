package edu.virginia.sde.reviews;

import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Class created by Krish
 */

public class UserService {

    public void createNewUser(TextField username, TextField password) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        User user = new User();
        user.setUsername(username.getText());
        user.setPassword(password.getText());

        session.persist(user);
        session.getTransaction().commit();

        session.close();
        HibernateUtil.shutdown();
    }

    public boolean isUsernameTaken(String username) {
        Session session = HibernateUtil.getSessionFactory().openSession();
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
