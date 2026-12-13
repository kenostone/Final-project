package com.studentmanagement.util;

import com.studentmanagement.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UtilTest {

    @Test
    void testSingleWord() {
        Assertions.assertEquals("Computer", Util.toTitleCase("computer"));
    }

    @Test
    void testMultipleWords() {
        assertEquals(
                "Computer Science And Math",
                Util.toTitleCase("computer science and math")
        );
    }

    @Test
    void testMixedCase() {
        assertEquals("Yi Wang", Util.toTitleCase("yI wANG"));
    }

    @Test
    void testExtraSpaces() {
        assertEquals("Yi Wang", Util.toTitleCase("  yi   wang  "));
    }

    @Test
    void testNull() {
        assertNull(Util.toTitleCase(null));
    }
}
