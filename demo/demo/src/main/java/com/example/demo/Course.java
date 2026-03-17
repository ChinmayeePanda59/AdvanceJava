package com.example.demo;

public class Course {

    private int cId;
    private String course;

    public Course() {
    }

    public Course(int cId, String course) {
        this.cId = cId;
        this.course = course;
    }

    public int getCId() {
        return cId;
    }

    public void setCId(int cId) {
        this.cId = cId;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}