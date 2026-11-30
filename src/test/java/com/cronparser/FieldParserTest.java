
package com.cronparser;

import org.junit.jupiter.api.Test;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

public class FieldParserTest {

    @Test
    void testWildcard() {
        TreeSet<Integer> result =
                FieldParser.expandField("*", 0, 5);

        assertEquals(
                new TreeSet<>(java.util.Arrays.asList(0, 1, 2, 3, 4, 5)),
                result
        );
    }

    @Test
    void testStepExpression() {
        TreeSet<Integer> result =
                FieldParser.expandField("*/15", 0, 59);

        assertEquals(
                new TreeSet<>(java.util.Arrays.asList(0, 15, 30, 45)),
                result
        );
    }

    @Test
    void testRange() {
        TreeSet<Integer> result =
                FieldParser.expandField("5-10", 0, 59);

        assertEquals(
                new TreeSet<>(java.util.Arrays.asList(5, 6, 7, 8, 9, 10)),
                result
        );
    }

    @Test
    void testCommaSeparatedValues() {
        TreeSet<Integer> result =
                FieldParser.expandField("1,5,10", 0, 59);

        assertEquals(
                new TreeSet<>(java.util.Arrays.asList(1, 5, 10)),
                result
        );
    }

    @Test
    void testInvalidRange() {
        assertThrows(
                IllegalArgumentException.class,
                () -> FieldParser.expandField("10-5", 0, 59)
        );
    }

    @Test
    void testInvalidStep() {
        assertThrows(
                IllegalArgumentException.class,
                () -> FieldParser.expandField("*/0", 0, 59)
        );
    }

    @Test
    void testOutOfRangeValue() {
        assertThrows(
                IllegalArgumentException.class,
                () -> FieldParser.expandField("70", 0, 59)
        );
    }
}
