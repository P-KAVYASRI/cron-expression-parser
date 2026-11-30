
package com.cronparser;

import java.util.TreeSet;

public class FieldParser {

    public static TreeSet<Integer> expandField(
            String expression, int min, int max) {

        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException(
                "Cron field cannot be empty");
        }

        if (min > max) {
            throw new IllegalArgumentException(
                "Invalid field boundaries");
        }

        TreeSet<Integer> values = new TreeSet<>();

        String[] parts = expression.split(",", -1);

        for (String part : parts) {

            part = part.trim();

            if (part.isEmpty()) {
                throw new IllegalArgumentException(
                    "Empty expression found");
            }

            String[] stepParts = part.split("/", -1);

            if (stepParts.length > 2) {
                throw new IllegalArgumentException(
                    "Invalid step expression: " + part);
            }

            String base = stepParts[0].trim();
            int step = 1;

            if (stepParts.length == 2) {
                step = parseNumber(stepParts[1].trim());

                if (step <= 0) {
                    throw new IllegalArgumentException(
                        "Step must be greater than zero");
                }
            }

            int start;
            int end;

            if (base.equals("*")) {
                start = min;
                end = max;
            }

            else if (base.contains("-")) {

                String[] rangeParts = base.split("-", -1);

                if (rangeParts.length != 2) {
                    throw new IllegalArgumentException(
                        "Invalid range: " + base);
                }

                start = parseNumber(rangeParts[0].trim());
                end = parseNumber(rangeParts[1].trim());

                if (start > end) {
                    throw new IllegalArgumentException(
                        "Range start cannot exceed range end");
                }
            }

            else {
                start = parseNumber(base);
                end = stepParts.length == 2 ? max : start;
            }

            if (start < min || end > max) {
                throw new IllegalArgumentException(
                    "Value must be between " + min + " and " + max);
            }

            for (int i = start; ; ) {

                values.add(i);

                if (end - i < step) {
                    break;
                }

                i += step;
            }
        }

        return values;
    }

    private static int parseNumber(String value) {

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid numeric value: " + value);
        }
    }
}