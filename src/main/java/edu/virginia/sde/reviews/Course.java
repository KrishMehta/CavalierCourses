package edu.virginia.sde.reviews;

import jakarta.persistence.*;

@Entity
@Table(name = "COURSES")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private int id;

    @Column(name = "COURSE_SUBJECT_MNEMONIC", nullable = false)
    private String mnemonic;

    @Column(name = "COURSE_NUMBER", nullable = false)
    private int number;

    @Column(name = "COURSE_NAME", nullable = false)
    private String name;

    @Column(name = "AVERAGE_COURSE_REVIEW_RATING", nullable = true)
    private double rating;

    public Course() {
    }

    public Course(int id, String mnemonic, int number, String name, double rating) {
        this.id = id;
        this.mnemonic = mnemonic;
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

    public String getMnemonic() {
        return mnemonic;
    }

    public void setMnemonic(String mnemonic) {
        this.mnemonic = mnemonic;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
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

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", mnemonic='" + mnemonic + '\'' +
                ", number=" + number +
                ", name='" + name + '\'' +
                ", rating=" + rating +
                '}';
    }
}

