package com.studentmanagement.model;

import com.studentmanagement.util.Util;
import lombok.Getter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Getter
@ToString
@EqualsAndHashCode
public class Department {

    private String departmentId;
    private String departmentName;

    private static int nextId = 1;

    // Constructor
    public Department(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    // Department name validation
    public static boolean isDepartmentNameValid(String departmentName) {

        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        return departmentName.matches("(?=.*[A-Za-z])[A-Za-z ]+");
    }

    // Custom setter
    public void setDepartmentName(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
