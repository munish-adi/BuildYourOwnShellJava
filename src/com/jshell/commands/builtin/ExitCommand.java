package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import java.io.InputStream;
import java.io.OutputStream;

public class ExitCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        int code = 0;
        if (args.length > 1) {
            try {
                code = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                // Ignore, keep code 0 or return error code
            }
        }
        context.exit();
        System.exit(code);
        return code;
    }
}
