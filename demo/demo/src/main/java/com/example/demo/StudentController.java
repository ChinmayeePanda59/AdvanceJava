package com.example.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    // In-memory storage
    private List<Student> students = new ArrayList<>();

    public StudentController() {
        // Sample data
        students.add(new Student(1, "Chinu", "Java"));
        students.add(new Student(2, "Pihu", "Python"));
        students.add(new Student(3, "Priya", "Web Development"));
    }

    // GET /student/{id}
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // POST /student
    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    // DELETE /student/{id}
    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student s = iterator.next();

            if (s.getId() == id) {
                iterator.remove();
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }
}