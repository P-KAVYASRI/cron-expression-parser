
package com.cronparser;

public class Main {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Usage:");
            System.out.println(
                "java -jar cron-expression-parser-1.0.0.jar \"<cron expression> <command>\"");
            return;
        }

        try {
            CronResult result = CronParser.parse(args[0]);

            System.out.println("\nExpanded Cron Expression:");
            System.out.println("--------------------------------");

            System.out.println(OutputFormatter.format(result));

            System.out.println("--------------------------------");
            System.out.println("Cron expression parsed successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
