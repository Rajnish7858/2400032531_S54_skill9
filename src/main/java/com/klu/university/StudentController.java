package com.klu.university;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {

    // In-memory student data
    private static final List<Student> students = Arrays.asList(
        new Student(1, "Alice",   "Computer Science",    2),
        new Student(2, "Bob",     "Information Technology", 3),
        new Student(3, "Charlie", "Electronics",         1),
        new Student(4, "Diana",   "Mechanical",          4),
        new Student(5, "Eve",     "Civil Engineering",   2)
    );

    // Task 2: GET /student/{id} - throws StudentNotFoundException for invalid ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        return students.stream()
                       .filter(s -> s.getId() == id)
                       .findFirst()
                       .map(ResponseEntity::ok)
                       .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // Task 5 & 8: GET /student/validate/{name} - throws InvalidInputException for blank/numeric name
    @GetMapping("/validate/{name}")
    public ResponseEntity<String> validateStudentName(@PathVariable String name) {
        if (name.matches(".*\\d.*")) {
            throw new InvalidInputException("Student name must not contain numbers: '" + name + "'");
        }
        if (name.trim().isEmpty()) {
            throw new InvalidInputException("Student name must not be blank.");
        }
        return ResponseEntity.ok("Valid student name: " + name);
    }

    // GET /student - returns all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }
}
