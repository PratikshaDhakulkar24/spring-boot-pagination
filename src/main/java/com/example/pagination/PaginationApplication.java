package com.example.pagination;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import com.example.pagination.entity.Student;
import com.example.pagination.repository.StudentRepository;

@SpringBootApplication
public class PaginationApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaginationApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadData(StudentRepository repo) {
        return args -> {
            repo.save(new Student("Amit", 85));
            repo.save(new Student("Neha", 90));
            repo.save(new Student("Rahul", 78));
            repo.save(new Student("Pooja", 88));
            repo.save(new Student("Sonal", 92));
            repo.save(new Student("Karan", 70));
            repo.save(new Student("Riya", 95));
            repo.save(new Student("Ankit", 80));
        };
    }
}
