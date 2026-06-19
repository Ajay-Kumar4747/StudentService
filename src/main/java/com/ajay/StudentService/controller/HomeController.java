package com.ajay.StudentService.controller;

import com.ajay.StudentService.entity.Student;
import com.ajay.StudentService.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class HomeController {

    @Autowired
    private StudentService service;

    @PostMapping("/save")
    public ResponseEntity<Student> save(@RequestBody Student student) {

        return new ResponseEntity<>(service.save(student), HttpStatus.CREATED);
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Student>> findAll() {

        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);

    }
}
