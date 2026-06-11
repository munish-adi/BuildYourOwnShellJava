package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import com.jshell.features.JobManager.Job;
import java.io.*;
import java.util.List;

public class JobsCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        List<Job> jobs = context.getJobManager().getJobs();
        for (Job job : jobs) {
            String status = job.isDone ? "Done" : "Running";
            out.write(String.format("[%d] %s %s\n", job.id, status, job.commandStr).getBytes());
        }
        return 0;
    }
}
