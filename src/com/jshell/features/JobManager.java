package com.jshell.features;

import java.util.ArrayList;
import java.util.List;

public class JobManager {
    public static class Job {
        public int id;
        public Process process;
        public String commandStr;
        public boolean isDone;

        public Job(int id, Process process, String commandStr) {
            this.id = id;
            this.process = process;
            this.commandStr = commandStr;
            this.isDone = false;
        }
    }

    private final List<Job> jobs = new ArrayList<>();
    private int nextId = 1;

    public void addJob(Process process, String commandStr) {
        Job job = new Job(nextId++, process, commandStr);
        jobs.add(job);
        System.out.println("[" + job.id + "] " + process.pid());
    }

    public List<Job> getJobs() {
        return jobs;
    }
    
    public void reapJobs() {
        for (Job job : jobs) {
            if (!job.isDone && !job.process.isAlive()) {
                job.isDone = true;
                System.out.println("\n[" + job.id + "] Done: " + job.commandStr);
            }
        }
        jobs.removeIf(j -> j.isDone);
    }
}
