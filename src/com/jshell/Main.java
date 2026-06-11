package com.jshell;

import com.jshell.core.Shell;
import com.jshell.io.TerminalUtils;

public class Main {
    public static void main(String[] args) {
        // Setup raw terminal if needed, though we will do it gracefully inside Shell
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            TerminalUtils.restoreTerminal();
        }));

        Shell shell = new Shell();
        shell.run();
    }
}
