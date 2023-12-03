package edu.virginia.sde.reviews;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "REVIEWS")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private int id;

    @Column(name = "RATING", nullable = false)
    private double rating;

    @Column(name = "COMMENT")
    private String comment;

    @Column(name = "TIMESTAMP", nullable = false)
    private Timestamp timestamp;

    @ManyToOne
    @JoinColumn(name = "COURSE_ID", nullable = false) //UNSURE ABOUT THIS
    private Course course;

    @ManyToOne
    @JoinColumn(name = "REVIEWER_ID", nullable = false) //UNSURE ABOUT THIS
    private User reviewer;

    public Review() {
    }

    public Review(int id, double rating, String comment, Timestamp timestamp, Course course, User reviewer) {
        this.id = id;
        this.rating = rating;
        this.comment = comment;
        this.timestamp = timestamp;
        this.course = course;
        this.reviewer = reviewer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating=" + rating +
                ", comment='" + comment + '\'' +
                ", timestamp=" + timestamp +
                ", course=" + course +
                ", reviewer=" + reviewer +
                '}';
    }

}
