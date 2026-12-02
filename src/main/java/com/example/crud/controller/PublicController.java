package com.example.crud.controller;

import com.example.crud.entity.Student;
import com.example.crud.repository.StudentRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {
    StudentRepository studentRepository;
    @PostMapping("/signup")
    public void signup(@RequestBody Student student){
        studentRepository.save(student);

    }

    @PostMapping("/signup")
    public void login(@RequestBody Student student){
        studentRepository.save(student);

    }

}
