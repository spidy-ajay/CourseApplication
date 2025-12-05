package com.CourseApplication.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseid;
    private String coursesub;
    private  String coursefess;

    public int getCourseid() {
        return courseid;
    }

    public void setCourseid(int courseid) {
        this.courseid = courseid;
    }

    public String getCoursesub() {
        return coursesub;
    }

    public void setCoursesub(String coursesub) {
        this.coursesub = coursesub;
    }

    public String getCoursefess() {
        return coursefess;
    }

    public void setCoursefess(String coursefess) {
        this.coursefess = coursefess;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseid=" + courseid +
                ", coursesub='" + coursesub + '\'' +
                ", coursefess='" + coursefess + '\'' +
                '}';
    }
}
