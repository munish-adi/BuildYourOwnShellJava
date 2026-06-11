package com.jshell.parser;

import java.util.ArrayList;
import java.util.List;

public class Parser {

    public static List<CommandNode> parse(List<Token> tokens) {
        List<CommandNode> pipeline = new ArrayList<>();
        CommandNode current = new CommandNode();
        pipeline.add(current);

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);

            switch (token.type) {
                case WORD:
                    current.args.add(token.value);
                    break;
                case PIPE:
                    current = new CommandNode();
                    pipeline.add(current);
                    break;
                case BACKGROUND:
                    current.isBackground = true;
                    break;
                case REDIRECT_IN:
                    if (i + 1 < tokens.size() && tokens.get(i + 1).type == Token.Type.WORD) {
                        current.redirectIn = tokens.get(i + 1).value;
                        i++;
                    }
                    break;
                case REDIRECT_OUT:
                    if (i + 1 < tokens.size() && tokens.get(i + 1).type == Token.Type.WORD) {
                        current.redirectOut = tokens.get(i + 1).value;
                        current.appendOut = false;
                        i++;
                    }
                    break;
                case REDIRECT_APPEND:
                    if (i + 1 < tokens.size() && tokens.get(i + 1).type == Token.Type.WORD) {
                        current.redirectOut = tokens.get(i + 1).value;
                        current.appendOut = true;
                        i++;
                    }
                    break;
                case REDIRECT_ERR:
                    if (i + 1 < tokens.size() && tokens.get(i + 1).type == Token.Type.WORD) {
                        current.redirectErr = tokens.get(i + 1).value;
                        current.appendErr = false;
                        i++;
                    }
                    break;
                case REDIRECT_ERR_APPEND:
                    if (i + 1 < tokens.size() && tokens.get(i + 1).type == Token.Type.WORD) {
                        current.redirectErr = tokens.get(i + 1).value;
                        current.appendErr = true;
                        i++;
                    }
                    break;
            }
        }

        // If the last command in pipeline has background flag, apply it to all or just last?
        // Usually `&` puts the whole pipeline in background. We can set it for the last node.
        
        // Return only valid nodes
        pipeline.removeIf(node -> node.args.isEmpty());
        return pipeline;
    }
}
