package edu.virginia.sde.reviews;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;
import java.util.OptionalDouble;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReviewService {

    public void saveReview(double rating, String comment, Timestamp timestamp, Course course, User user) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            if (doesReviewAlreadyExist(course, user)) {
                deleteReview(course, user);
            }

            Review review = new Review();
            review.setRating(rating);
            review.setComment(comment);
            review.setTimestamp(timestamp);
            review.setCourse(course);
            review.setUser(user);

            session.persist(review);
            session.getTransaction().commit();

            OptionalDouble optionalAverageRating = getAverageRatingForCourse(course);
            if (optionalAverageRating.isPresent()) {
                session.beginTransaction();
                course.setRating(optionalAverageRating.getAsDouble());
                session.merge(course);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public void deleteReview(Course course, User user) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.course = :course AND " +
                    "review.user = :user", Review.class);
            query.setParameter("course", course);
            query.setParameter("user", user);

            Review review = query.uniqueResult();

            session.remove(review);
            session.getTransaction().commit();

            if (review != null) {
                OptionalDouble optionalAverageRating = getAverageRatingForCourse(course);
                session.beginTransaction();
                course.setRating(optionalAverageRating.isPresent() ? optionalAverageRating.getAsDouble() : null);
                session.merge(course);
                session.getTransaction().commit();
            } else {
                session.getTransaction().rollback();
            }
        } catch (Exception e) {
            session.getTransaction().rollback();
        } finally {
            session.close();
        }
    }

    public boolean doesReviewAlreadyExist(Course course, User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(review) FROM Review review WHERE " +
                    "review.course = :course AND review.user = :user", Long.class);
            query.setParameter("course", course);
            query.setParameter("user", user);
            return query.getSingleResult() > 0;
        }
    }

    public List<Review> getReviewsForCourse(Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE " +
                    "review.course = :course", Review.class);
            query.setParameter("course", course);
            return query.getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public List<Review> getReviewsForReviewer(User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE " +
                    "review.user = :user", Review.class);
            query.setParameter("user", user);
            return query.getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public Review getReview(Course course, User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE " +
                    "review.course = :course AND review.user = :user", Review.class);
            query.setParameter("course", course);
            query.setParameter("user", user);
            return query.uniqueResult();
        } catch (Exception e) {
            return null;
        }
    }

    public List<Review> getAllReviews() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Review", Review.class).getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public OptionalDouble getAverageRatingForCourse(Course course) {
        List<Review> reviews = getReviewsForCourse(course);
        return reviews.stream().mapToDouble(Review::getRating).average();
    }

}