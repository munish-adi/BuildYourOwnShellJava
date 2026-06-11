package com.jshell.features;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PathResolver {
    private final Environment environment;

    public PathResolver(Environment environment) {
        this.environment = environment;
    }

    public String resolve(String command) {
        if (command.contains(File.separator)) {
            return Files.isExecutable(Paths.get(command)) ? command : null;
        }

        String pathEnv = environment.get("PATH");
        if (pathEnv == null || pathEnv.isEmpty()) return null;

        String[] directories = pathEnv.split(File.pathSeparator);
        for (String dir : directories) {
            Path file = Paths.get(dir, command);
            if (Files.isExecutable(file) && !Files.isDirectory(file)) {
                return file.toAbsolutePath().toString();
            }
        }
        return null;
    }
}
