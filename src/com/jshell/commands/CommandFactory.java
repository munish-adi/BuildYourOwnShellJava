package com.jshell.commands;

import com.jshell.commands.builtin.*;
import com.jshell.core.ShellContext;
import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private static final Map<String, Command> BUILTINS = new HashMap<>();

    static {
        BUILTINS.put("echo", new EchoCommand());
        BUILTINS.put("exit", new ExitCommand());
        BUILTINS.put("type", new TypeCommand());
        BUILTINS.put("pwd", new PwdCommand());
        BUILTINS.put("cd", new CdCommand());
        BUILTINS.put("history", new HistoryCommand());
        BUILTINS.put("jobs", new JobsCommand());
        BUILTINS.put("declare", new DeclareCommand());
        BUILTINS.put("complete", new CompleteCommand());
    }

    public static Command getCommand(String name, ShellContext context) {
        if (BUILTINS.containsKey(name)) {
            return BUILTINS.get(name);
        }

        String resolvedPath = context.getPathResolver().resolve(name);
        if (resolvedPath != null) {
            return new ExternalCommand(resolvedPath);
        }

        return null;
    }

    public static boolean isBuiltin(String name) {
        return BUILTINS.containsKey(name);
    }
}
