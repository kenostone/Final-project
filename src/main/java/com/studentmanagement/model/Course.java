package com.studentmanagement.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import com.studentmanagement.Util;
import com.studentmanagement.model.Department;
import com.studentmanagement.model.Student;
import com.studentmanagement.model.Assignment;
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {

    @EqualsAndHashCode.Include
    private String courseId;

    private String courseName;
    private int credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    private static int nextId = 1;

    public Course(String courseName, int credits, Department department) {
        this.courseId = String.format("C-%s-%02d",
                department.getDepartmentId(), nextId++);
        this.courseName = courseName == null ? null : Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;

        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }

        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    public void registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return;
        }

        registeredStudents.add(student);
        student.addCourseFromCourse(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
    }

    public void dropStudent(Student student) {
        int index = registeredStudents.indexOf(student);

        if (index == -1) {
            return;
        }

        registeredStudents.remove(index);
        student.removeCourseFromCourse(this);

        for (Assignment assignment : assignments) {
            if (index < assignment.getScores().size()) {
                assignment.getScores().remove(index);
            }
        }

        if (index < finalScores.size()) {
            finalScores.remove(index);
        }
    }

    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedTotal = 0;
            double totalWeight = 0;

            for (Assignment assignment : assignments) {
                if (i < assignment.getScores().size()) {
                    Integer score = assignment.getScores().get(i);

                    if (score != null) {
                        weightedTotal += score * assignment.getWeight();
                        totalWeight += assignment.getWeight();
                    }
                }
            }

            if (totalWeight > 0) {
                averages[i] = (int) Math.round(weightedTotal / totalWeight);
            }
        }

        return averages;
    }

    public void addAssignment(Assignment assignment) {
        if (assignment == null) {
            return;
        }

        double currentWeight = 0;

        for (Assignment existing : assignments) {
            currentWeight += existing.getWeight();
        }

        if (currentWeight + assignment.getWeight() > 100) {
            return;
        }

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScores();
        }
    }

    public void displayScores() {
        System.out.println("Course: " + courseName);

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.println(
                    registeredStudents.get(i).toSimplifiedString()
                            + " - Average: " + calcStudentsAverage()[i]
            );
        }
    }

    public String toSimplifiedString() {
        return courseId + " - " + courseName;
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId
                + ", Name: " + courseName
                + ", Credits: " + credits
                + ", Department: " + department
                + ", Assignments: " + assignments
                + ", Registered Students: " + registeredStudents
                + ", Final Scores: " + finalScores;
    }
}
