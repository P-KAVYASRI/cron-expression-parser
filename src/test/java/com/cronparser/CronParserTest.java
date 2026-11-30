
package com.cronparser;

import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.TreeSet;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class CronParserTest {

    @Test
    void testValidCronExpression() {

        CronResult cronResult =
                CronParser.parse("*/15 0 1,15 * 1-5 /usr/bin/find");

        Map<String, TreeSet<Integer>> result =
                cronResult.getFields();

        assertEquals(
                new TreeSet<>(Arrays.asList(0, 15, 30, 45)),
                result.get("minute")
        );

        assertEquals(
                new TreeSet<>(Arrays.asList(0)),
                result.get("hour")
        );

        assertEquals(
                new TreeSet<>(Arrays.asList(1, 15)),
                result.get("day of month")
        );

        assertEquals(12, result.get("month").size());

        assertEquals(
                new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5)),
                result.get("day of week")
        );

        assertEquals("/usr/bin/find", cronResult.getCommand());
    }

    @Test
    void testEveryDayAtNoon() {

        CronResult cronResult =
                CronParser.parse("0 12 * * * backup");

        Map<String, TreeSet<Integer>> result =
                cronResult.getFields();

        assertEquals(0, result.get("minute").first());
        assertEquals(12, result.get("hour").first());

        assertEquals(31, result.get("day of month").size());
        assertEquals(12, result.get("month").size());
    }

    @Test
    void testInvalidNumberOfFields() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("*/15 0 * *")
        );
    }

    @Test
    void testInvalidMinute() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("70 0 * * * backup")
        );
    }

    @Test
    void testEmptyExpression() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("")
        );
    }

    @Test
    void testExtraWhitespace() {

        CronResult cronResult =
                CronParser.parse("  0   12   *   *   *   /usr/bin/backup  ");

        Map<String, TreeSet<Integer>> result =
                cronResult.getFields();

        assertEquals(0, result.get("minute").first());
        assertEquals(12, result.get("hour").first());
    }

    @Test
    void testInvalidRange() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("0 0 10-5 * * backup")
        );
    }

    @Test
    void testZeroStep() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("*/0 0 * * * backup")
        );
    }

    @Test
    void testInvalidMonth() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("0 0 * 13 * backup")
        );
    }

    @Test
    void testMultipleSeparators() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("0,,15 0 * * * backup")
        );
    }

    @Test
    void testInvalidCharacters() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("abc 0 * * * backup")
        );
    }

    @Test
    void testCommandWithSpaces() {

        CronResult result =
                CronParser.parse("*/5 * * * * /usr/bin/find /home/user");

        assertEquals(
                "/usr/bin/find /home/user",
                result.getCommand()
        );
    }

    @Test
    void testMissingCommand() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronParser.parse("*/15 0 1,15 * 1-5")
        );
    }
}
