package com.example.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class CourseController {

    private List<Course> courses = new ArrayList<>();

    public CourseController() {
        courses.add(new Course(101, "Java"));
        courses.add(new Course(102, "Python"));
        courses.add(new Course(103, "Web Development"));
    }

    // GET all courses (extra useful)
    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return courses;
    }

    // GET by ID
    @GetMapping("/course/{id}")
public Course getCourseById(@PathVariable int id) {
    for (Course c : courses) {
        if (c.getCId() == id) {
            return c;
        }
    }
    return null;
}

    // POST
    @PostMapping("/course")
    public Course addCourse(@RequestBody Course course) {
        courses.add(course);
        return course;
    }

    // DELETE
    @DeleteMapping("/course/{id}")
    public String deleteCourse(@PathVariable int id) {

        Iterator<Course> iterator = courses.iterator();

        while (iterator.hasNext()) {
            Course c = iterator.next();

            if (c.getCId() == id) {
                iterator.remove();
                return "Course deleted successfully";
            }
        }

        return "Course not found";
    }
}