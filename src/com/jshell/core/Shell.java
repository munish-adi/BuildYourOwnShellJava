package com.jshell.core;

import com.jshell.commands.PipelineCommand;
import com.jshell.io.TerminalReader;
import com.jshell.io.TerminalUtils;
import com.jshell.parser.CommandNode;
import com.jshell.parser.Lexer;
import com.jshell.parser.Parser;
import com.jshell.parser.Token;

import java.util.List;

public class Shell {
    private final ShellContext context;

    public Shell() {
        this.context = new ShellContext();
    }

    public void run() {
        TerminalUtils.setRawTerminal();
        TerminalReader reader = new TerminalReader(context.getHistoryManager());

        while (context.isRunning()) {
            context.getJobManager().reapJobs();
            System.out.print("$ ");
            System.out.flush();

            try {
                String input = reader.readLine();
                if (input == null) {
                    break; // EOF
                }

                input = input.trim();
                if (input.isEmpty()) {
                    continue;
                }

                context.getHistoryManager().add(input);

                List<Token> tokens = Lexer.tokenize(input, context.getEnvironment());
                List<CommandNode> pipeline = Parser.parse(tokens);

                if (!pipeline.isEmpty()) {
                    PipelineCommand cmd = new PipelineCommand(pipeline);
                    // Pass System.in/out/err to the pipeline, restoring normal terminal state if calling external commands
                    TerminalUtils.restoreTerminal();
                    cmd.execute(context, null, System.in, System.out, System.err);
                    TerminalUtils.setRawTerminal();
                }

            } catch (Exception e) {
                System.err.println("\nError: " + e.getMessage());
            }
        }

        TerminalUtils.restoreTerminal();
    }
}
