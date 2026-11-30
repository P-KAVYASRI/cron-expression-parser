
package com.cronparser;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     CRON EXPRESSION PARSER");
        System.out.println("================================");

        System.out.println("\nEnter a cron expression:");
        System.out.println("Example: */15 0 1,15 * 1-5 /usr/bin/find /home");

        System.out.print("\nCron Expression: ");

        String expression = scanner.nextLine();

        try {

            // Parse the cron expression
            CronResult result = CronParser.parse(expression);

            // Display formatted output
            System.out.println("\nExpanded Cron Expression:");
            System.out.println("--------------------------------");

            System.out.println(OutputFormatter.format(result));

            System.out.println("--------------------------------");
            System.out.println("Cron expression parsed successfully!");

        } catch (IllegalArgumentException e) {

            System.out.println("\nError: " + e.getMessage());

        } finally {
            scanner.close();
        }
    }
}
