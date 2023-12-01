package edu.virginia.sde.reviews;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "REVIEWS")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private int id;

    @Column(name = "RATING", nullable = false)
    private int rating;

    @Column(name = "TIMESTAMP", nullable = false)
    private Date timestamp;

    @Column(name = "COMMENTS")
    private String comments;

    @ManyToOne
    @JoinColumn(name = "COURSE_ID", nullable = false) //UNSURE ABOUT THIS
    private Course course;

    @ManyToOne
    @JoinColumn(name = "REVIEWER_ID", nullable = false) //UNSURE ABOUT THIS
    private User reviewer;

    public Review() {
    }

    public Review(int id, int rating, Date timestamp, String comments, Course course, User reviewer) {
        this.id = id;
        this.rating = rating;
        this.timestamp = timestamp;
        this.comments = comments;
        this.course = course;
        this.reviewer = reviewer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }
}
