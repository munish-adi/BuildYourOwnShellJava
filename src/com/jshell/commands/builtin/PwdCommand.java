package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import java.io.InputStream;
import java.io.OutputStream;

public class PwdCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        String pwd = System.getProperty("user.dir");
        out.write((pwd + "\n").getBytes());
        return 0;
    }
}
