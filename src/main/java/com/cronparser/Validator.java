package com.cronparser;

public class Validator {

    public static void validateField(
            String expression, int min, int max) {

        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException(
                "Cron field cannot be empty");
        }

        try {
            FieldParser.expandField(expression, min, max);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Invalid cron field: " + expression +
                ". Reason: " + e.getMessage());
        }
    }

    public static void validateCronExpression(String[] fields) {

        if (fields == null || fields.length != 5) {
            throw new IllegalArgumentException(
                "Cron expression must contain exactly 5 fields");
        }

        validateField(fields[0], 0, 59);  // Minute
        validateField(fields[1], 0, 23);  // Hour
        validateField(fields[2], 1, 31);  // Day of month
        validateField(fields[3], 1, 12);  // Month
        validateField(fields[4], 0, 7);   // Day of week
    }
}
