package com.jshell.core;

import com.jshell.features.Environment;
import com.jshell.features.HistoryManager;
import com.jshell.features.JobManager;
import com.jshell.features.PathResolver;
import com.jshell.completion.CompletionRegistry;

public class ShellContext {
    private final Environment environment;
    private final HistoryManager historyManager;
    private final JobManager jobManager;
    private final PathResolver pathResolver;
    private final CompletionRegistry completionRegistry;
    private boolean isRunning;

    public ShellContext() {
        this.environment = new Environment();
        this.historyManager = new HistoryManager();
        this.jobManager = new JobManager();
        this.pathResolver = new PathResolver(this.environment);
        this.completionRegistry = new CompletionRegistry();
        this.isRunning = true;
    }

    public Environment getEnvironment() { return environment; }
    public HistoryManager getHistoryManager() { return historyManager; }
    public JobManager getJobManager() { return jobManager; }
    public PathResolver getPathResolver() { return pathResolver; }
    public CompletionRegistry getCompletionRegistry() { return completionRegistry; }

    public boolean isRunning() { return isRunning; }
    public void exit() { this.isRunning = false; }
}
