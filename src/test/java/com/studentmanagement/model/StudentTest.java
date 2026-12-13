
package com.studentmanagement.model;

import com.studentmanagement.model.Gender;
import com.studentmanagement.model.Student;
import com.studentmanagement.model.Department;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testStudentConstructor() {
        Student student = new Student(
                "john smith",
                Gender.MALE,
                null,
                null
        );

        assertNotNull(student.getStudentId());
        assertTrue(student.getStudentId().matches("S\\d{6}"));
        assertEquals("John Smith", student.getStudentName());
        assertEquals(Gender.MALE, student.getGender());
        assertNull(student.getAddress());
        assertNull(student.getDepartment());
        assertNotNull(student.getRegisteredCourses());
        assertTrue(student.getRegisteredCourses().isEmpty());
    }

    @Test
    void testToSimplifiedString() {
        Student student = new Student(
                "jane doe",
                Gender.FEMALE,
                null,
                null
        );

        assertEquals(
                student.getStudentId() + " - Jane Doe",
                student.toSimplifiedString()
        );
    }

    @Test
    void testToString() {
        Student student = new Student(
                "alex brown",
                Gender.MALE,
                null,
                null
        );

        String result = student.toString();

        assertTrue(result.contains(student.getStudentId()));
        assertTrue(result.contains("Alex Brown"));
        assertTrue(result.contains("MALE"));
        assertTrue(result.contains("Registered Courses"));
    }

    @Test
    void testStudentNameTitleCase() {
        Student student = new Student(
                "MARY JANE",
                Gender.FEMALE,
                null,
                null
        );

        assertEquals("Mary Jane", student.getStudentName());
    }
}
