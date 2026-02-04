package com.example.pagination.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import java.util.List;
import com.example.pagination.entity.Student;
import com.example.pagination.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {

 private final StudentRepository repo;

 public StudentController(StudentRepository repo) {
  this.repo = repo;
 }

 @PostMapping
 public Student add(@RequestBody Student s) {
  return repo.save(s);
 }

 @GetMapping
 public Page<Student> getAll(
  @RequestParam(defaultValue="0") int page,
  @RequestParam(defaultValue="5") int size,
  @RequestParam(defaultValue="id") String sortBy
 ) {
  Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
  return repo.findAll(pageable);
 }
}