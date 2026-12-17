
package com.sanjay.studentapi;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @GetMapping
    public ResponseEntity<?> getStudent(
            @RequestParam(required = false) String name) {

        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Error: Student name cannot be empty");
        }

        return ResponseEntity.ok(
                "Student found successfully: " + name
        );
    }

    @PostMapping
    public ResponseEntity<?> addStudent(
            @Valid @RequestBody StudentRequest student) {

        return ResponseEntity.ok(
                "Student added successfully: " + student.getName()
        );
    }
}
