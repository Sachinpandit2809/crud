package com.example.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.entity.Student;
import com.example.crud.repository.StudentRepository;

@RestController
public class StudentController {
    @Autowired
    StudentRepository studentRepository;

    // GET ALL THE STUDENT FROM STUDENT TABLE
    @GetMapping("/students") // localhost:8080/students
    public List<Student> getAllStudent(){
     List<Student> students =    studentRepository.findAll();
     return students;
    }
    @GetMapping("/students/{id}") //localhost:8080/students/2
    public Student  getStudent(@PathVariable int id) {
       Student student =  studentRepository.findById(id).get();
        return student;
    }

    @PostMapping("/students/add")
    @ResponseStatus(code = HttpStatus.CREATED )
    public void createStudent(@RequestBody Student student){

        studentRepository.save(student);
    }

    @PutMapping("/students/update/{id}")
    public Student  updateStudent(@PathVariable int id){
        Student student = studentRepository.findById(id).get();
        student.setName("Suman");
        student.setPercentage(93);
        studentRepository.save(student);
        return student;
    }

    @DeleteMapping("/students/delete/{id}")
    public String removeStudent(@PathVariable int id){
      Student student =   studentRepository.findById(id).get();
      //String name = student.getName();
      studentRepository.delete(student);

//      return name + " has been by deleted sachin " ;
        return student.toString();
    }
}

