package com.example.demo1;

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
public class TaskController {

    // In-memory storage
    private List<Task> tasks = new ArrayList<>();

    public TaskController() {
        // Sample data
        tasks.add(new Task(1, "Brush","Pending"));
        tasks.add(new Task(2, "Exercise", "Completed"));
        tasks.add(new Task(3, "Read Book", "Pending"));
    }

    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
         return tasks;
}

    // GET /task/{id}
    @GetMapping("/task/{id}")
    public Task getTaskById(@PathVariable int id) {
        for (Task s : tasks) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null; }    

    

    // POST /task
    @PostMapping("/task")
    public Task addTask(@RequestBody Task task) {
        tasks.add(task);
        return task;
    }

    @GetMapping("/task/status/{status}")
    public List<Task> getByStatus(@PathVariable String status) {
    List <Task> list = new ArrayList<>();
    for (Task s : tasks) {
        if (s.getStatus().equalsIgnoreCase(status)) {
            list.add(s);
        }
    }
    return list;
}




    // DELETE /task/{id}
    @DeleteMapping("/task/{id}")
    public String deleteTask(@PathVariable int id) {

        Iterator<Task> iterator = tasks.iterator();

        while (iterator.hasNext()) {
            Task s = iterator.next();

            if (s.getId() == id) {
                iterator.remove();
                return "Task deleted successfully";
            }
        }

        return "Task not found";
    }
}


