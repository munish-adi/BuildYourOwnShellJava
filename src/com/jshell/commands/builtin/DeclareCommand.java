package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import java.io.*;
import java.util.Map;

public class DeclareCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        if (args.length == 1) {
            for (Map.Entry<String, String> entry : context.getEnvironment().getAll().entrySet()) {
                out.write((entry.getKey() + "=" + entry.getValue() + "\n").getBytes());
            }
        } else {
            for (int i = 1; i < args.length; i++) {
                String[] parts = args[i].split("=", 2);
                if (parts.length == 2) {
                    context.getEnvironment().set(parts[0], parts[1]);
                } else {
                    context.getEnvironment().set(parts[0], "");
                }
            }
        }
        return 0;
    }
}
