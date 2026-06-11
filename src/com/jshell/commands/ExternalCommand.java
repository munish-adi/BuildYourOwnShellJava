package com.jshell.commands;

import com.jshell.core.ShellContext;
import java.io.InputStream;
import java.io.OutputStream;

public class ExternalCommand implements Command {
    private final String executablePath;

    public ExternalCommand(String executablePath) {
        this.executablePath = executablePath;
    }

    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        args[0] = executablePath; // Replace alias/name with absolute path if needed
        ProcessBuilder pb = new ProcessBuilder(args);
        
        // Pass environment variables
        pb.environment().putAll(context.getEnvironment().getAll());

        // We could map in, out, err to the ProcessBuilder, but since we are handling streams manually 
        // for pipes, we start the process and pump data.
        Process process = pb.start();

        // If it's part of a background job, we don't block
        // This is handled by PipelineCommand / Shell. Here we just pump and wait if not backgrounded.
        
        Thread outThread = new Thread(() -> {
            try { process.getInputStream().transferTo(out); } catch (Exception e) {}
        });
        Thread errThread = new Thread(() -> {
            try { process.getErrorStream().transferTo(err); } catch (Exception e) {}
        });
        Thread inThread = new Thread(() -> {
            if (in != System.in) { // Only transfer if it's a pipe/redirect
                try { 
                    in.transferTo(process.getOutputStream()); 
                    process.getOutputStream().close();
                } catch (Exception e) {}
            }
        });

        outThread.start();
        errThread.start();
        inThread.start();

        int exitCode = process.waitFor();
        outThread.join();
        errThread.join();
        
        return exitCode;
    }
}
