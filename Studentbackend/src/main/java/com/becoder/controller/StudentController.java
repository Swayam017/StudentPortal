package com.becoder.controller;

import com.becoder.model.Student;
import com.becoder.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = {"http://localhost:5173"})
public class StudentController {

    @Autowired
    private StudentRepository studentRepo;

    // ✅ Get student by ID (used in Profile.jsx)
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentRepo.findById(id).orElseThrow());
    }

    // ✅ Update student profile (used in save button in Profile.jsx)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        Student s = studentRepo.findById(id).orElseThrow();

        s.setName(updatedStudent.getName());
        s.setEmail(updatedStudent.getEmail());
        s.setPhone(updatedStudent.getPhone());
        s.setAddress(updatedStudent.getAddress());

        studentRepo.save(s);
        return ResponseEntity.ok(s);
    }
}
