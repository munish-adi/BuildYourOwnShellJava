package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import java.io.InputStream;
import java.io.OutputStream;

public class EchoCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < args.length; i++) {
            sb.append(args[i]);
            if (i < args.length - 1) {
                sb.append(" ");
            }
        }
        sb.append("\n");
        out.write(sb.toString().getBytes());
        out.flush();
        return 0;
    }
}
