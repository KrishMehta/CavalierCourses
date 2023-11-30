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
    private double rating;

    @Column(name = "TIME", nullable = false)
    private Date time;

    @Column(name = "COMMENTS", nullable = false)
    private String comments;

    public Review() {
    }

    public Review(int id, double rating, Date time, String comments) {
        this.id = id;
        this.rating = rating;
        this.time = time;
        this.comments = comments;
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

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating=" + rating +
                ", time=" + time +
                ", comments='" + comments + '\'' +
                '}';
    }
}
