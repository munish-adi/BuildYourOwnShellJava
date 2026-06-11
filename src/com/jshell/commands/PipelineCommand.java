package com.jshell.commands;

import com.jshell.core.ShellContext;
import com.jshell.parser.CommandNode;
import java.io.*;
import java.util.List;

public class PipelineCommand implements Command {
    private final List<CommandNode> nodes;

    public PipelineCommand(List<CommandNode> nodes) {
        this.nodes = nodes;
    }

    @Override
    public int execute(ShellContext context, String[] dummyArgs, InputStream in, OutputStream out, OutputStream err) throws Exception {
        int exitCode = 0;
        InputStream currentIn = in;

        for (int i = 0; i < nodes.size(); i++) {
            CommandNode node = nodes.get(i);
            boolean isLast = (i == nodes.size() - 1);

            InputStream cmdIn = currentIn;
            OutputStream cmdOut = out;
            OutputStream cmdErr = err;

            PipedInputStream nextIn = null;
            PipedOutputStream nextOut = null;

            // Handle Pipes
            if (!isLast) {
                nextIn = new PipedInputStream();
                nextOut = new PipedOutputStream(nextIn);
                cmdOut = nextOut;
            }

            // Handle Input Redirection
            if (node.redirectIn != null) {
                cmdIn = new FileInputStream(node.redirectIn);
            }

            // Handle Output Redirection
            if (node.redirectOut != null) {
                cmdOut = new FileOutputStream(node.redirectOut, node.appendOut);
            }

            // Handle Error Redirection
            if (node.redirectErr != null) {
                cmdErr = new FileOutputStream(node.redirectErr, node.appendErr);
            }

            // Get Command
            String cmdName = node.args.get(0);
            Command command = CommandFactory.getCommand(cmdName, context);

            if (command == null) {
                System.err.println(cmdName + ": command not found");
                return 127;
            }

            String[] args = node.args.toArray(new String[0]);
            
            if (node.isBackground && isLast) {
                // Background execution (simplified for last command)
                // In a real shell, the entire pipeline goes to background.
                Command finalCommand = command;
                InputStream finalIn = cmdIn;
                OutputStream finalOut = cmdOut;
                OutputStream finalErr = cmdErr;
                Thread bgThread = new Thread(() -> {
                    try {
                        finalCommand.execute(context, args, finalIn, finalOut, finalErr);
                    } catch (Exception e) {}
                });
                bgThread.start();
                // context.getJobManager().addJob(...) // Ideally we pass the Process here if it's external
                return 0;
            } else {
                exitCode = command.execute(context, args, cmdIn, cmdOut, cmdErr);
            }

            // Close intermediate pipe streams
            if (cmdOut == nextOut) {
                nextOut.close();
            }
            if (cmdIn != in && cmdIn != System.in) {
                cmdIn.close();
            }
            
            currentIn = nextIn;
        }

        return exitCode;
    }
}
