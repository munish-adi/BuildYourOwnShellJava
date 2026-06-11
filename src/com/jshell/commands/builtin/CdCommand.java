package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import java.io.*;
import java.nio.file.*;

public class CdCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        String path = args.length > 1 ? args[1] : System.getProperty("user.home");
        if (path.equals("~")) {
            path = System.getProperty("user.home");
        }
        
        Path newPath = Paths.get(path);
        if (!newPath.isAbsolute()) {
            newPath = Paths.get(System.getProperty("user.dir"), path);
        }
        
        newPath = newPath.normalize();
        
        if (Files.isDirectory(newPath)) {
            System.setProperty("user.dir", newPath.toString());
        } else {
            err.write(("cd: " + path + ": No such file or directory\n").getBytes());
            return 1;
        }
        return 0;
    }
}
