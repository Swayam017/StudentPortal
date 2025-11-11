package com.becoder.controller;

import org.springframework.web.bind.annotation.*;

import com.becoder.dto.RegisterRequest;
import com.becoder.model.Student;
import com.becoder.model.User;
import com.becoder.repository.StudentRepository;
import com.becoder.repository.UserRepository;
import com.becoder.service.JwtService;

import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired private UserRepository userRepo;
  @Autowired private StudentRepository studentRepo;
  @Autowired private PasswordEncoder passwordEncoder;
  @Autowired private JwtService jwtService;

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

      if (userRepo.findByUsername(req.getEmail()).isPresent()) {
          return ResponseEntity.badRequest().body(Map.of("error", "Email already registered"));
      }

      // ✅ Save Student first
      Student student = new Student();
      student.setName(req.getName());
      student.setEmail(req.getEmail());
      student.setPhone(req.getPhone());
      student.setAddress(req.getAddress());
      studentRepo.save(student);

      // ✅ Create Login User linked to student
      User user = new User();
      user.setUsername(req.getEmail());
      user.setPassword(passwordEncoder.encode(req.getPassword()));
      user.setStudent(student);
      userRepo.save(user);

      return ResponseEntity.ok(Map.of(
              "message", "Registration successful",
              "studentId", student.getId()
      ));
  }


  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody Map<String,String> body) {

	  String username = body.get("username");
      String password = body.get("password");

      Optional<User> uopt = userRepo.findByUsername(username);

      if(uopt.isEmpty() || !passwordEncoder.matches(password, uopt.get().getPassword())) {
        return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
      }

      String token = jwtService.generateToken(username);

      return ResponseEntity.ok(Map.of(
          "token", token,
          "userId", uopt.get().getId(),
          "studentId", uopt.get().getStudent().getId()
      ));
  }

}
