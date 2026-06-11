package com.jshell.io;

import com.jshell.features.HistoryManager;
import java.io.IOException;

public class TerminalReader {
    private final HistoryManager historyManager;
    private int historyIndex;

    public TerminalReader(HistoryManager historyManager) {
        this.historyManager = historyManager;
        this.historyIndex = historyManager.getHistory().size();
    }

    public String readLine() throws IOException {
        StringBuilder buffer = new StringBuilder();
        int cursor = 0;
        this.historyIndex = historyManager.getHistory().size();

        while (true) {
            int c = System.in.read();
            if (c == -1 || c == 4) { // EOF or Ctrl-D
                if (buffer.length() == 0) return null;
                break;
            } else if (c == '\n' || c == '\r') {
                System.out.println();
                break;
            } else if (c == 127 || c == 8) { // Backspace
                if (cursor > 0) {
                    buffer.deleteCharAt(cursor - 1);
                    cursor--;
                    System.out.print("\b \b");
                }
            } else if (c == 27) { // Escape sequence
                int next1 = System.in.read();
                int next2 = System.in.read();
                if (next1 == '[') {
                    if (next2 == 'A') { // Up arrow
                        if (historyIndex > 0) {
                            historyIndex--;
                            clearLine(cursor);
                            buffer.setLength(0);
                            buffer.append(historyManager.getHistory().get(historyIndex));
                            System.out.print(buffer.toString());
                            cursor = buffer.length();
                        }
                    } else if (next2 == 'B') { // Down arrow
                        if (historyIndex < historyManager.getHistory().size() - 1) {
                            historyIndex++;
                            clearLine(cursor);
                            buffer.setLength(0);
                            buffer.append(historyManager.getHistory().get(historyIndex));
                            System.out.print(buffer.toString());
                            cursor = buffer.length();
                        } else if (historyIndex == historyManager.getHistory().size() - 1) {
                            historyIndex++;
                            clearLine(cursor);
                            buffer.setLength(0);
                            cursor = 0;
                        }
                    } else if (next2 == 'C') { // Right arrow
                        if (cursor < buffer.length()) {
                            System.out.print("\033[C");
                            cursor++;
                        }
                    } else if (next2 == 'D') { // Left arrow
                        if (cursor > 0) {
                            System.out.print("\033[D");
                            cursor--;
                        }
                    }
                }
            } else if (c == '\t') { // Tab completion
                // For simplicity in this base version, we'll just insert a tab or ignore.
                // Full completion logic would invoke Completer here.
            } else if (c >= 32 && c <= 126) {
                buffer.insert(cursor, (char) c);
                System.out.print((char) c);
                cursor++;
                // Handle inserting in middle of string
                if (cursor < buffer.length()) {
                    System.out.print(buffer.substring(cursor));
                    for (int i = 0; i < buffer.length() - cursor; i++) {
                        System.out.print("\b");
                    }
                }
            }
        }
        return buffer.toString();
    }

    private void clearLine(int cursor) {
        for (int i = 0; i < cursor; i++) {
            System.out.print("\b \b");
        }
    }
}
