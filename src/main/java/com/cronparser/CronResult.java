
package com.cronparser;

import java.util.Map;
import java.util.TreeSet;

public class CronResult {

    private final Map<String, TreeSet<Integer>> fields;
    private final String command;

    public CronResult(Map<String, TreeSet<Integer>> fields, String command) {
        this.fields = fields;
        this.command = command;
    }

    public Map<String, TreeSet<Integer>> getFields() {
        return fields;
    }

    public String getCommand() {
        return command;
    }
}
