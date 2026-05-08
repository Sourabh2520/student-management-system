package com.studentms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.studentms.entity.Student;
import com.studentms.exception.ResourceNotFoundException;
import com.studentms.repository.StudentRepository;
import com.studentms.service.StudentServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student student;

    @BeforeEach
    void setup() {

        student = new Student();

        student.setId(1L);
        student.setName("Sourabh");
        student.setEmail("sourabh@gmail.com");
        student.setCourse("Java");
        student.setMobile("9876543210");
    }

    /**
     * Test Create Student
     */
    @Test
    void testCreateStudent() {

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(false);

        when(studentRepository.save(student))
                .thenReturn(student);

        Student savedStudent = studentService.createStudent(student);

        assertEquals("Sourabh", savedStudent.getName());
        assertEquals("sourabh@gmail.com", savedStudent.getEmail());

        verify(studentRepository, times(1)).save(student);
    }

    /**
     * Test Duplicate Email Exception
     */
    @Test
    void testCreateStudentWithDuplicateEmail() {

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            studentService.createStudent(student);
        });

        verify(studentRepository, never()).save(any(Student.class));
    }

    /**
     * Test Get All Students
     */
    @Test
    void testGetAllStudents() {

        Student student2 = new Student();

        student2.setId(2L);
        student2.setName("Rahul");
        student2.setEmail("rahul@gmail.com");

        when(studentRepository.findAll())
                .thenReturn(Arrays.asList(student, student2));

        List<Student> students = studentService.getAllStudents();

        assertEquals(2, students.size());
    }

    /**
     * Test Get Student By ID
     */
    @Test
    void testGetStudentById() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student foundStudent = studentService.getStudentById(1L);

        assertEquals("Sourabh", foundStudent.getName());
    }

    /**
     * Test Student Not Found Exception
     */
    @Test
    void testGetStudentByIdNotFound() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            studentService.getStudentById(1L);
        });
    }

    /**
     * Test Update Student
     */
    @Test
    void testUpdateStudent() {

        Student updatedDetails = new Student();

        updatedDetails.setName("Updated Sourabh");
        updatedDetails.setEmail("updated@gmail.com");
        updatedDetails.setCourse("Spring Boot");
        updatedDetails.setMobile("9999999999");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(studentRepository.existsByEmailAndIdNot(
                updatedDetails.getEmail(), 1L))
                .thenReturn(false);

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        Student updatedStudent =
                studentService.updateStudent(1L, updatedDetails);

        assertEquals("Updated Sourabh", updatedStudent.getName());
    }

    /**
     * Test Delete Student
     */
    @Test
    void testDeleteStudent() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        doNothing().when(studentRepository).delete(student);

        studentService.deleteStudent(1L);

        verify(studentRepository, times(1)).delete(student);
    }
}




















/*
package com.studentms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.studentms.entity.Student;
import com.studentms.repository.StudentRepository;
import com.studentms.service.StudentServiceImpl;

public class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    public StudentServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetStudentById() {

        Student student = new Student();

        student.setId(1L);
        student.setName("Sourabh");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Sourabh", result.getName());
    }
}
*/