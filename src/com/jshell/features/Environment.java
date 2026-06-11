package com.jshell.features;

import java.util.HashMap;
import java.util.Map;

public class Environment {
    private final Map<String, String> variables;

    public Environment() {
        variables = new HashMap<>();
        // Inherit OS environment variables
        variables.putAll(System.getenv());
    }

    public String get(String name) {
        return variables.getOrDefault(name, "");
    }

    public void set(String name, String value) {
        variables.put(name, value);
    }
    
    public Map<String, String> getAll() {
        return variables;
    }
}
