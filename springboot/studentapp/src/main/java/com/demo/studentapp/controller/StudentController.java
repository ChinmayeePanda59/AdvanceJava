package com.demo.studentapp.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.studentapp.model.Student;
import com.demo.studentapp.service.StudentService;
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    // In-memory storage
    private List<Student> students = new ArrayList<>();

    public StudentController() {
        // Sample data
        students.add(new Student(1, "Chinu","24cse072.chinmayeepanda@giet.edu"));
        students.add(new Student(2, "Pihu", "pihu@giet.edu"));
        students.add(new Student(3, "Rima", "rima@giet.edu"));
    }

@GetMapping
public List<Student> getAll() {
return service.getAllStudents();
}





@PostMapping
public Student addStudent(@RequestBody Student s) {
return service.saveStudent(s);
}

@GetMapping("/{id}")
public Student getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null; } 

        // POST /task
    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

@DeleteMapping("/{id}")
public String delete(@PathVariable int id) {
service.deleteStudent(id);
return "Deleted successfully";
}
}
