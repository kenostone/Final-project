package com.studentmanagement.util.model;

import com.studentmanagement.model.Address;
import com.studentmanagement.model.Province;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testValidPostalCode() {
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }

    @Test
    void testInvalidPostalCode() {
        assertFalse(Address.isPostalCodeValid("A1B2"));
        assertFalse(Address.isPostalCodeValid("ABCDEF"));
        assertFalse(Address.isPostalCodeValid("123456"));
        assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    void testPostalCodeUppercase() {
        Address address = new Address(
                123, "Main Street", "Toronto",
                Province.ON, "a1b2c3"
        );

        assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    void testInvalidPostalCodeConstructor() {
        Address address = new Address(
                123, "Main Street", "Toronto",
                Province.ON, "INVALID"
        );

        assertEquals(0, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }

    @Test
    void testSetPostalCode() {
        Address address = new Address(
                123, "Main Street", "Toronto",
                Province.ON, "A1B2C3"
        );

        address.setPostalCode("b2c3d4");

        assertEquals("B2C3D4", address.getPostalCode());
    }

    @Test
    void testInvalidPostalCodeSetter() {
        Address address = new Address(
                123, "Main Street", "Toronto",
                Province.ON, "A1B2C3"
        );

        address.setPostalCode("INVALID");

        assertEquals("A1B2C3", address.getPostalCode());
    }
}
