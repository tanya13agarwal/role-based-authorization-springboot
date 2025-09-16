package com.Auth.RoleBasedAuthorization.controller;

import com.Auth.RoleBasedAuthorization.entity.Student;
import com.Auth.RoleBasedAuthorization.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class Controller {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/")
    public String greet(){
        return "hello World";
    }
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        System.out.println("inside /students");
        return studentRepository.findAll();
    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        Student existingStudent = studentRepository.findById(id).get();

        existingStudent.setName(student.getName());
        existingStudent.setMarks(student.getMarks());

        studentRepository.save(existingStudent);
        return existingStudent;
    }

    @DeleteMapping("/students/{id}")
    public Map<String, Boolean> deleteStudent(@PathVariable int id) {

        Student existingStudent = studentRepository.findById(id).get();
        studentRepository.delete(existingStudent);

        Map<String, Boolean> response = new HashMap<String, Boolean>();
        response.put("deleted", Boolean.TRUE);
        return response;
    }
}
