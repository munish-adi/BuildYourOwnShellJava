package com.jshell.io;

import java.io.IOException;

public class TerminalUtils {
    private static String ttyConfig;

    public static void setRawTerminal() {
        try {
            ttyConfig = stty("-g");
            // Set raw mode but allow Ctrl-C (isig) if needed. 
            // Often "raw -echo" is enough, we will use "raw -echo" and handle chars manually
            stty("raw -echo");
        } catch (Exception e) {
            System.err.println("Failed to set raw terminal mode");
        }
    }

    public static void restoreTerminal() {
        if (ttyConfig != null) {
            try {
                stty(ttyConfig);
            } catch (Exception e) {
                System.err.println("Failed to restore terminal mode");
            }
        }
    }

    private static String stty(final String args) throws IOException, InterruptedException {
        Process p = Runtime.getRuntime().exec(new String[]{"sh", "-c", "stty " + args + " < /dev/tty"});
        p.waitFor();
        return new String(p.getInputStream().readAllBytes()).trim();
    }
}
