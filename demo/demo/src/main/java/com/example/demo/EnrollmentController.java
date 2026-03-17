package com.example.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class EnrollmentController {

    private List<Enrollment> enrollments = new ArrayList<>();

    // Sample data
    public EnrollmentController() {
        Student s1 = new Student(1, "Rahul", "Java");
        Course c1 = new Course(101, "Java");

        enrollments.add(new Enrollment(1, s1, c1));
    }

    // GET /enrollment/{id}
    @GetMapping("/enrollment/{id}")
    public Enrollment getEnrollmentById(@PathVariable int id) {
        for (Enrollment e : enrollments) {
            if (e.getEid() == id) {
                return e;
            }
        }
        return null;
    }

    // POST /enrollment
    @PostMapping("/enrollment")
    public Enrollment addEnrollment(@RequestBody Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    // DELETE /enrollment/{id}
    @DeleteMapping("/enrollment/{id}")
    public String deleteEnrollment(@PathVariable int id) {

        Iterator<Enrollment> iterator = enrollments.iterator();

        while (iterator.hasNext()) {
            Enrollment e = iterator.next();

            if (e.getEid() == id) {
                iterator.remove();
                return "Enrollment deleted successfully";
            }
        }

        return "Enrollment not found";
    }
}