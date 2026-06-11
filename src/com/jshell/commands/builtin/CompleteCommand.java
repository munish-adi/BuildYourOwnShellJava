package com.jshell.commands.builtin;

import com.jshell.commands.Command;
import com.jshell.core.ShellContext;
import com.jshell.completion.CompletionSpec;
import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CompleteCommand implements Command {
    @Override
    public int execute(ShellContext context, String[] args, InputStream in, OutputStream out, OutputStream err) throws Exception {
        if (args.length >= 4 && args[1].equals("-W")) {
            String wordsStr = args[2];
            String targetCommand = args[3];
            
            if (wordsStr.startsWith("\"") && wordsStr.endsWith("\"")) {
                wordsStr = wordsStr.substring(1, wordsStr.length() - 1);
            } else if (wordsStr.startsWith("'") && wordsStr.endsWith("'")) {
                wordsStr = wordsStr.substring(1, wordsStr.length() - 1);
            }
            
            final String finalWordsStr = wordsStr;
            
            context.getCompletionRegistry().register(targetCommand, prefix -> {
                return Arrays.stream(finalWordsStr.split("\\s+"))
                        .filter(w -> w.startsWith(prefix))
                        .collect(Collectors.toList());
            });
            return 0;
        } else {
            err.write("Usage: complete -W \"words\" command\n".getBytes());
            return 1;
        }
    }
}
