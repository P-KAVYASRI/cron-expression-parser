
package com.cronparser;

import java.util.Map;
import java.util.TreeSet;
import java.util.LinkedHashMap;
import java.util.Arrays;

public class CronParser {

    public static CronResult parse(String cronExpression) {

        if (cronExpression == null || cronExpression.isBlank()) {
            throw new IllegalArgumentException(
                "Cron expression cannot be empty");
        }

        // Split into five cron fields and the remaining command
        String[] parts = cronExpression.trim().split("\\s+", 6);

        if (parts.length != 6 || parts[5].isBlank()) {
            throw new IllegalArgumentException(
                "Cron expression must contain 5 time fields and a command");
        }

        // Validate only the first five fields
        String[] fields = Arrays.copyOfRange(parts, 0, 5);
        Validator.validateCronExpression(fields);

        Map<String, TreeSet<Integer>> result = new LinkedHashMap<>();

        result.put("minute",
                FieldParser.expandField(fields[0], 0, 59));

        result.put("hour",
                FieldParser.expandField(fields[1], 0, 23));

        result.put("day of month",
                FieldParser.expandField(fields[2], 1, 31));

        result.put("month",
                FieldParser.expandField(fields[3], 1, 12));

        result.put("day of week",
                FieldParser.expandField(fields[4], 0, 7));

        return new CronResult(result, parts[5]);
    }
}
