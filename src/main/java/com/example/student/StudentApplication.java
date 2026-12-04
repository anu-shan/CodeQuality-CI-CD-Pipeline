package com.example.student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/students")
public class StudentApplication {
    
    private final Map<Integer, Student> students = new HashMap<>();

    public StudentApplication() {
        students.put(1, new Student(1, "Anu", "Java"));
        students.put(2, new Student(2, "shanthosh", "Python"));
        students.put(3, new Student(3, "Aadhiran", "DevOps"));
         students.put(4, new Student(4, "Anu priyanka", "Testing"));
    }

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }

    @GetMapping
    public Collection<Student> getAllStudents() {
        return students.values();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return students.get(id);
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        students.put(student.getId(), student);
        return student;
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        if (students.remove(id) != null) {
            return "Student deleted successfully";
        }
        return "Student not found";
    }
}

class Student {
    private int id;
    private String name;
    private String course;

    public Student() {}

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
