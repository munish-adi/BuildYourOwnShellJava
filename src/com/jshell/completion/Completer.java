package com.jshell.completion;

import com.jshell.core.ShellContext;
import java.util.List;
import java.util.ArrayList;

public class Completer {
    private final ShellContext context;

    public Completer(ShellContext context) {
        this.context = context;
    }

    public List<String> complete(String buffer) {
        // Basic stub for completer logic
        return new ArrayList<>();
    }
}
