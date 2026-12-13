
package com.studentmanagement.model;

import com.studentmanagement.model.Assignment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {

    @Test
    void testAssignmentConstructor() {
        Assignment assignment = new Assignment("Final Exam", 40);

        assertNotNull(assignment.getAssignmentId());
        assertTrue(assignment.getAssignmentId().matches("A\\d{2,}"));
        assertEquals("Final Exam", assignment.getAssignmentName());
        assertEquals(40, assignment.getWeight());
        assertNotNull(assignment.getScores());
        assertTrue(assignment.getScores().isEmpty());
    }

    @Test
    void testCalcAssignmentAvg() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(70);

        assertEquals(80.0, assignment.calcAssignmentAvg());
    }

    @Test
    void testCalcAssignmentAvgIgnoresNull() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(100);

        assertEquals(90.0, assignment.calcAssignmentAvg());
    }

    @Test
    void testCalcAssignmentAvgEmptyList() {
        Assignment assignment = new Assignment("Quiz", 20);

        assertEquals(0.0, assignment.calcAssignmentAvg());
    }

    @Test
    void testGenerateRandomScores() {
        Assignment assignment = new Assignment("Quiz", 20);

        for (int i = 0; i < 100; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScores();

        assertEquals(100, assignment.getScores().size());

        for (Integer score : assignment.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }
}
