package edu.virginia.sde.reviews;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "COURSES")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private int id;

    @Column(name = "SUBJECT", nullable = false)
    private String subject;

    @Column(name = "NUMBER", nullable = false)
    private String number;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "RATING")
    private double rating;

    @OneToMany(mappedBy = "course")
    private List<Review> reviews;

    public Course() {
    }

    public Course(int id, String subject, String number, String name, double rating) {
        this.id = id;
        this.subject = subject;
        this.number = number;
        this.name = name;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", subject='" + subject + '\'' +
                ", number=" + number +
                ", name='" + name + '\'' +
                ", rating=" + rating +
                '}';
    }

}

