package com.cronparser;

import java.util.Map;
import java.util.TreeSet;

public class OutputFormatter {

    public static String format(CronResult cronResult) {

        StringBuilder output = new StringBuilder();

        Map<String, TreeSet<Integer>> cronData =
                cronResult.getFields();

        for (Map.Entry<String, TreeSet<Integer>> entry
                : cronData.entrySet()) {

            output.append(String.format("%-14s", entry.getKey()));

            for (Integer value : entry.getValue()) {
                output.append(value).append(" ");
            }

            output.append("\n");
        }

        output.append(String.format("%-14s%s%n",
                "command", cronResult.getCommand()));

        return output.toString();
    }
}