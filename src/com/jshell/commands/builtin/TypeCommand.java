package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.commands.CommandFactory;
import com.jshell.core.ShellContext;
import java.io.InputStream;
import java.io.OutputStream;

public class TypeCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        if (args.length < 2) return 0;
        
        String target = args[1];
        if (CommandFactory.isBuiltin(target)) {
            out.write((target + " is a shell builtin\n").getBytes());
        } else {
            String resolved = context.getPathResolver().resolve(target);
            if (resolved != null) {
                out.write((target + " is " + resolved + "\n").getBytes());
            } else {
                err.write((target + ": not found\n").getBytes());
                return 1;
            }
        }
        return 0;
    }
}
