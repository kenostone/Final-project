package com.studentmanagement.util.model;
import com.studentmanagement.model.Department;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    @Test
    void testValidDepartmentName() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    @Test
    void testInvalidDepartmentName() {
        assertFalse(Department.isDepartmentNameValid("Computer123"));
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid("12345"));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    void testDepartmentConstructor() {
        Department department = new Department("computer science");

        assertTrue(department.getDepartmentId().matches("D\\d{2}"));
        assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    void testInvalidDepartmentConstructor() {
        Department department = new Department("Computer123");

        assertNull(department.getDepartmentId());
        assertNull(department.getDepartmentName());
    }

    @Test
    void testDepartmentNameSetter() {
        Department department = new Department("mathematics");

        department.setDepartmentName("computer science");

        assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    void testInvalidDepartmentNameSetter() {
        Department department = new Department("mathematics");

        department.setDepartmentName("Math123");

        assertEquals("Mathematics", department.getDepartmentName());
    }
}
