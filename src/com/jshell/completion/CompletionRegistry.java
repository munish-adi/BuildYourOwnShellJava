package com.jshell.completion;

import java.util.HashMap;
import java.util.Map;

public class CompletionRegistry {
    private final Map<String, CompletionSpec> registry = new HashMap<>();

    public void register(String command, CompletionSpec spec) {
        registry.put(command, spec);
    }

    public CompletionSpec get(String command) {
        return registry.get(command);
    }

    public void unregister(String command) {
        registry.remove(command);
    }
}
