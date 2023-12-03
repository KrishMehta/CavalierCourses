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

    public void saveReview(double rating, String comment, Timestamp timestamp, Course course, User reviewer) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            if (doesReviewAlreadyExist(course, reviewer)) {
                deleteReview(course, reviewer);
            }

            Review review = new Review();
            review.setRating(rating);
            review.setComment(comment);
            review.setTimestamp(timestamp);
            review.setCourse(course);
            review.setReviewer(reviewer);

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

    public void deleteReview(Course course, User reviewer) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.course = :course AND " +
                    "review.reviewer = :reviewer", Review.class);
            query.setParameter("course", course);
            query.setParameter("reviewer", reviewer);

            Review review = query.uniqueResult();

            session.remove(review);
            session.getTransaction().commit();

            if (review != null) {
                OptionalDouble optionalAverageRating = getAverageRatingForCourse(course);
                session.beginTransaction();
                if (optionalAverageRating.isPresent()) {
                    course.setRating(optionalAverageRating.getAsDouble());
                } else {
                    course.setRating(null);
                }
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

    public List<Review> getReviewsForCourse(Course course) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.course = :course", Review.class);
            query.setParameter("course", course);
            return query.getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public List<Review> getReviewsForReviewer(User reviewer) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.reviewer = :reviewer", Review.class);
            query.setParameter("reviewer", reviewer);
            return query.getResultList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public Review getReview(Course course, User reviewer) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Review> query = session.createQuery("FROM Review review WHERE review.course = :course AND " +
                    "review.reviewer = :reviewer", Review.class);
            query.setParameter("course", course);
            query.setParameter("reviewer", reviewer);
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

    public boolean doesReviewAlreadyExist(Course course, User reviewer) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT COUNT(review) FROM Review review WHERE " +
                    "review.course = :course AND review.reviewer = :reviewer", Long.class);
            query.setParameter("course", course);
            query.setParameter("reviewer", reviewer);
            long count = query.getSingleResult();
            return count > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public OptionalDouble getAverageRatingForCourse(Course course) {
        List<Review> reviews = getReviewsForCourse(course);
        return reviews.stream().mapToDouble(Review::getRating).average();
    }

}