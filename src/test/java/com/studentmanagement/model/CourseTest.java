
package com.studentmanagement.model;
import com.studentmanagement.model.Course;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    private Department createDepartment() {
        return new Department("Computer Science");
    }

    @Test
    void testCourseConstructor() {
        Course course = new Course(
                "Programming",
                3,
                createDepartment()
        );

        assertNotNull(course.getCourseId());
        assertTrue(course.getCourseId().matches("C-D\\d{2,}-\\d{2,}"));
        assertEquals("Programming", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertNotNull(course.getDepartment());
        assertTrue(course.getAssignments().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
        assertTrue(course.getFinalScores().isEmpty());
    }

    @Test
    void testIsAssignmentWeightValid() {
        Course course = new Course("Programming", 3, createDepartment());

        course.addAssignment(new Assignment("Midterm", 40));
        course.addAssignment(new Assignment("Final", 60));

        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void testRegisterStudent() {
        Course course = new Course("Programming", 3, createDepartment());
        Assignment assignment = new Assignment("Midterm", 100);

        course.addAssignment(assignment);

        Student student = new Student("John Smith", Gender.MALE, null, null);

        course.registerStudent(student);

        assertEquals(1, course.getRegisteredStudents().size());
        assertTrue(student.getRegisteredCourses().contains(course));
        assertEquals(1, assignment.getScores().size());
        assertNull(assignment.getScores().get(0));
        assertEquals(1, course.getFinalScores().size());
        assertNull(course.getFinalScores().get(0));
    }

    @Test
    void testDropStudent() {
        Course course = new Course("Programming", 3, createDepartment());
        course.addAssignment(new Assignment("Midterm", 100));

        Student student = new Student("Jane Doe", Gender.FEMALE, null, null);

        course.registerStudent(student);
        course.dropStudent(student);

        assertTrue(course.getRegisteredStudents().isEmpty());
        assertFalse(student.getRegisteredCourses().contains(course));
        assertTrue(course.getAssignments().get(0).getScores().isEmpty());
        assertTrue(course.getFinalScores().isEmpty());
    }

    @Test
    void testCalcStudentsAverage() {
        Course course = new Course("Programming", 3, createDepartment());

        Student student = new Student("Alex Brown", Gender.MALE, null, null);
        course.registerStudent(student);

        Assignment midterm = new Assignment("Midterm", 40);
        Assignment finalExam = new Assignment("Final", 60);

        course.addAssignment(midterm);
        course.addAssignment(finalExam);

        midterm.getScores().set(0, 80);
        finalExam.getScores().set(0, 90);

        int[] averages = course.calcStudentsAverage();

        assertArrayEquals(new int[]{86}, averages);
    }

    @Test
    void testAddAssignmentAfterRegistration() {
        Course course = new Course("Programming", 3, createDepartment());

        Student student = new Student("Mary Jane", Gender.FEMALE, null, null);
        course.registerStudent(student);

        Assignment assignment = new Assignment("Quiz", 100);
        course.addAssignment(assignment);

        assertEquals(1, course.getAssignments().size());
        assertEquals(1, assignment.getScores().size());
        assertNull(assignment.getScores().get(0));
    }

    @Test
    void testGenerateScores() {
        Course course = new Course("Programming", 3, createDepartment());

        Student student = new Student("Sam Lee", Gender.MALE, null, null);
        course.registerStudent(student);

        Assignment assignment = new Assignment("Quiz", 100);
        course.addAssignment(assignment);

        course.generateScores();

        assertNotNull(assignment.getScores().get(0));
        assertTrue(
                assignment.getScores().get(0) >= 0
                        && assignment.getScores().get(0) <= 100
        );
    }
}
