package com.jshell.features;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private final List<String> history;
    private final File historyFile;

    public HistoryManager() {
        this.history = new ArrayList<>();
        this.historyFile = new File(System.getProperty("user.home"), ".jshell_history");
        load();
    }

    public void add(String command) {
        if (command == null || command.trim().isEmpty()) return;
        history.add(command);
        save();
    }

    public List<String> getHistory() {
        return history;
    }

    private void load() {
        if (!historyFile.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(historyFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            // Ignore load errors
        }
    }

    private void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(historyFile))) {
            for (String cmd : history) {
                writer.write(cmd);
                writer.newLine();
            }
        } catch (IOException e) {
            // Ignore save errors
        }
    }
}
