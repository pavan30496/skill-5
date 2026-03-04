package com.klu.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.klu.entity.Student;

@SpringBootApplication
public class SpringAutowiringApplication implements CommandLineRunner {

    @Autowired
    private Student student;

    public static void main(String[] args) {
        SpringApplication.run(SpringAutowiringApplication.class, args);
    }

    @Override
    public void run(String... args) {
        student.display();
    }
}