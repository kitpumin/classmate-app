package com.classmate.classmate_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.classmate.classmate_backend.model")
@EnableJpaRepositories(basePackages = "com.classmate.classmate_backend.repository")
public class ClassmateBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClassmateBackendApplication.class, args);
    }
}