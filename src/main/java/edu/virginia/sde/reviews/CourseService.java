package edu.virginia.sde.reviews;

import javafx.scene.control.Alert.AlertType;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CourseService {

    private static Session session;

    public boolean addCourse(String subject, String number, String name) {
        if (doesCourseAlreadyExist(subject, number, name)) {
            Alert alert = new Alert(AlertType.ERROR, "Course already exists",
                    "The course " + subject + " " + number + ": " + name + " already exists.");
            alert.display();
            return false;
        } else {
            Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();

            Course course = new Course();
            course.setSubject(subject);
            course.setNumber(number);
            course.setName(name);

            session.persist(course);
            session.getTransaction().commit();

            return true;
        }
    }

    private boolean doesCourseAlreadyExist(String subject, String number, String name) {
        session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Query<Long> query = session.createQuery("SELECT COUNT(course) FROM Course course WHERE " +
                    "course.subject = :subject AND course.number = :number AND course.name = :name", Long.class);
            query.setParameter("subject", subject);
            query.setParameter("number", number);
            query.setParameter("name", name);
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

    public Course getCourse() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Course> query = session.createQuery("FROM Course course WHERE course.id = :id", Course.class);
        query.setParameter("id", CourseSearchController.getCourseID());
        return query.getSingleResult();
    }

    public List<Course> getAllCourses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Course";
            return session.createQuery(hql, Course.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

}

