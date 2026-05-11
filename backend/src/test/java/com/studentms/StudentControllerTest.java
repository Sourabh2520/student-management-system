package com.studentms;

import com.studentms.controller.StudentController;
import com.studentms.entity.Student;
import com.studentms.service.StudentService;

import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    public StudentControllerTest() {

        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetStudentById() {

        Student student = new Student();

        student.setId(1L);
        student.setName("Sourabh");
        student.setEmail("sourabh@gmail.com");

        when(studentService.getStudentById(1L))
                .thenReturn(student);

        Student result =
                studentController.getStudentById(1L)
                        .getBody()
                        .getData();

        assertEquals("Sourabh", result.getName());

        assertEquals("sourabh@gmail.com",
                result.getEmail());
    }

    @Test
    public void testGetAllStudents() {

        List<Student> list = new ArrayList<>();

        Student student = new Student();

        student.setId(1L);
        student.setName("Sourabh");

        list.add(student);

        when(studentService.getAllStudents())
                .thenReturn(list);

        List<Student> result =
                studentController.getAllStudents()
                        .getBody()
                        .getData();

        assertEquals(1, result.size());

        assertEquals("Sourabh",
                result.get(0).getName());
    }

    @Test
    public void testCreateStudent() {

        Student student = new Student();

        student.setId(1L);
        student.setName("Sourabh");
        student.setEmail("sourabh@gmail.com");

        when(studentService.createStudent(student))
                .thenReturn(student);

        Student result =
                studentController.createStudent(student)
                        .getBody()
                        .getData();

        assertEquals("Sourabh",
                result.getName());
    }
}