package edu.virginia.sde.reviews;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReviewService {
    private static Session session;

    public boolean changeReview(int rating, Date timestamp, String comments, Course course, User reviewer) {

        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        Review review = new Review();
        review.setRating(rating);
        review.setTimestamp(timestamp);
        review.setComments(comments);
        review.setCourse(course);
        review.setReviewer(reviewer);

        session.persist(course);
        session.getTransaction().commit();

        return true;
    }

    public List<Review> getReviewsForCourse(Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.course = :course", Review.class);
            query.setParameter("course", course);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<Review> getReviewsForReviewer(User reviewer) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.reviewer = :reviewer", Review.class);
            query.setParameter("reviewer", reviewer);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

}


