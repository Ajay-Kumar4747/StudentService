package com.ajay.StudentService.utils;

import com.ajay.StudentService.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DatabaseUtils extends JpaRepository<Student, String> {
}
