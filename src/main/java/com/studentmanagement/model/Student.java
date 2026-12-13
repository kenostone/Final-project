
package com.studentmanagement.model;

import com.studentmanagement.Util;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Student {

    @EqualsAndHashCode.Include
    private String studentId;

    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    public Student(String studentName, Gender gender,
                   Address address, Department department) {

        this.studentId = String.format("S%06d", nextId++);
        this.studentName = studentName == null ? null : Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public void registerCourse(Course course) {
        if (course != null && !registeredCourses.contains(course)) {
            course.registerStudent(this);
        }
    }

    public void dropCourse(Course course) {
        if (course != null && registeredCourses.contains(course)) {
            course.dropStudent(this);
        }
    }

    void addCourseFromCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            registeredCourses.add(course);
        }
    }

    void removeCourseFromCourse(Course course) {
        registeredCourses.remove(course);
    }

    public String toSimplifiedString() {
        return studentId + " - " + studentName;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append("Student ID: ").append(studentId);
        result.append(", Name: ").append(studentName);
        result.append(", Gender: ").append(gender);
        result.append(", Address: ").append(address);
        result.append(", Department: ").append(department);
        result.append(", Registered Courses: [");

        for (int i = 0; i < registeredCourses.size(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(registeredCourses.get(i).toSimplifiedString());
        }

        result.append("]");

        return result.toString();
    }
}
