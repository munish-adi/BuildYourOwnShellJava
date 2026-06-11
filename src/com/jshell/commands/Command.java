package com.jshell.commands;

import com.jshell.core.ShellContext;
import java.io.InputStream;
import java.io.OutputStream;

public interface Command {
    /**
     * Executes the command.
     *
     * @param context The shell context containing environment, history, etc.
     * @param args    The arguments for the command (including the command name itself).
     * @param in      The input stream.
     * @param out     The normal output stream (stdout).
     * @param err     The error output stream (stderr).
     * @return The exit status code.
     */
    int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception;
}
