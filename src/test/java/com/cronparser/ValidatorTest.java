
package com.cronparser;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {

    // Test valid individual field
    @Test
    void testValidField() {
        assertDoesNotThrow(
            () -> Validator.validateField("*/15", 0, 59)
        );
    }

    // Test empty field
    @Test
    void testEmptyField() {
        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateField("", 0, 59)
        );
    }

    // Test invalid field value
    @Test
    void testInvalidField() {
        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateField("70", 0, 59)
        );
    }

    // Test valid complete cron expression
    @Test
    void testValidCronExpression() {
        String[] fields = {"*/15", "0", "1,15", "*", "1-5"};

        assertDoesNotThrow(
            () -> Validator.validateCronExpression(fields)
        );
    }

    // Test fewer than five fields
    @Test
    void testMissingFields() {
        String[] fields = {"*/15", "0", "*", "*"};

        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateCronExpression(fields)
        );
    }

    // Test more than five fields
    @Test
    void testExtraFields() {
        String[] fields = {"*/15", "0", "*", "*", "1-5", "2026"};

        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateCronExpression(fields)
        );
    }

    // Test null fields
    @Test
    void testNullFields() {
        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateCronExpression(null)
        );
    }

    // Test invalid minute boundary
    @Test
    void testInvalidMinute() {
        String[] fields = {"60", "0", "*", "*", "*"};

        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateCronExpression(fields)
        );
    }

    // Test invalid hour boundary
    @Test
    void testInvalidHour() {
        String[] fields = {"0", "24", "*", "*", "*"};

        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateCronExpression(fields)
        );
    }

    // Test invalid month boundary
    @Test
    void testInvalidMonth() {
        String[] fields = {"0", "12", "*", "13", "*"};

        assertThrows(
            IllegalArgumentException.class,
            () -> Validator.validateCronExpression(fields)
        );
    }
}
