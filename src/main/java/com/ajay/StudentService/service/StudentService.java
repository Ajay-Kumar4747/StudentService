package com.ajay.StudentService.service;

import com.ajay.StudentService.entity.Student;
import com.ajay.StudentService.utils.DatabaseUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private DatabaseUtils utils;


    public Student save(Student student) {
        return utils.save(student);
    }

    public List<Student> findAll() {
        return utils.findAll();
    }
}
