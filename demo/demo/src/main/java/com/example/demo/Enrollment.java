package com.example.demo;

public class Enrollment {

    private int eid;
    private Student student;
    private Course course;

    public Enrollment() {
    }

    public Enrollment(int eid, Student student, Course course) {
        this.eid = eid;
        this.student = student;
        this.course = course;
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}