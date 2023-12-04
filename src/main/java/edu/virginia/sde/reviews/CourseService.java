package edu.virginia.sde.reviews;

import javafx.scene.control.Alert.AlertType;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CourseService {

    public boolean addCourse(String subject, String number, String name) {
        if (doesCourseAlreadyExist(subject, number, name)) {
            Alert alert = new Alert(AlertType.ERROR, "Course already exists",
                    "The course " + subject + " " + number + ": " + name + " already exists.");
            alert.display();
            return false;
        }

        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();

            Course course = new Course();
            course.setSubject(subject);
            course.setNumber(number);
            course.setName(name);

            session.persist(course);
            session.getTransaction().commit();

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean doesCourseAlreadyExist(String subject, String number, String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(course) FROM Course course WHERE " +
                    "course.subject = :subject AND course.number = :number AND LOWER(course.name) = :name", Long.class);
            query.setParameter("subject", subject);
            query.setParameter("number", number);
            query.setParameter("name", name.toLowerCase());
            return query.getSingleResult() > 0;
        }
    }

    public Course getCourse(Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Course> query = session.createQuery("FROM Course course WHERE " +
                    "course.subject = :subject AND course.number = :number AND course.rating =:rating AND course.name = :name", Course.class);
            query.setParameter("subject", course.getSubject());
            query.setParameter("number", course.getNumber());
            query.setParameter("rating", course.getRating());
            query.setParameter("name", course.getName());
            return query.uniqueResult();
        } catch (Exception e) {
            return null;
        }
    }

    public Course getCourse() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Course.class, CourseSearchController.getCourseID());
        } catch (Exception e) {
            return null;
        }
    }

    public List<Course> getAllCourses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Course", Course.class).getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

}