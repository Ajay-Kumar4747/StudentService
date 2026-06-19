package com.ajay.StudentService;

import com.ajay.StudentService.entity.Student;
import com.ajay.StudentService.service.StudentService;
import com.ajay.StudentService.utils.DatabaseUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentTests {

    @Mock
    DatabaseUtils utils;

    @InjectMocks
    StudentService service;

    @Test
    public void saveTest() {
        Student stud = new Student("1","Anil",29);
        when(utils.save(stud)).thenReturn(stud);
        Student saved = service.save(stud);
        assertNotNull(saved);
        assertEquals(stud, saved);
        verify(utils, times(1)).save(stud);


    }

}
