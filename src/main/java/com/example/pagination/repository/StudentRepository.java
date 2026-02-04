package com.example.pagination.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pagination.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}
