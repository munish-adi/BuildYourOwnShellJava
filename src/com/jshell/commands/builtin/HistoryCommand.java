package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import java.io.*;
import java.util.List;

public class HistoryCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        List<String> hist = context.getHistoryManager().getHistory();
        for (int i = 0; i < hist.size(); i++) {
            out.write(String.format(" %5d  %s\n", i + 1, hist.get(i)).getBytes());
        }
        return 0;
    }
}
