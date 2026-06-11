package com.jshell.parser;

import com.jshell.features.Environment;
import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private enum State {
        NORMAL, SINGLE_QUOTE, DOUBLE_QUOTE, ESCAPED, ESCAPED_IN_DQ
    }

    public static List<Token> tokenize(String input, Environment env) {
        List<Token> tokens = new ArrayList<>();
        StringBuilder currentWord = new StringBuilder();
        State state = State.NORMAL;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            switch (state) {
                case NORMAL:
                    if (c == '\\') {
                        state = State.ESCAPED;
                    } else if (c == '\'') {
                        state = State.SINGLE_QUOTE;
                    } else if (c == '"') {
                        state = State.DOUBLE_QUOTE;
                    } else if (Character.isWhitespace(c)) {
                        if (currentWord.length() > 0) {
                            addToken(tokens, currentWord.toString());
                            currentWord.setLength(0);
                        }
                    } else if (c == '|') {
                        if (currentWord.length() > 0) {
                            addToken(tokens, currentWord.toString());
                            currentWord.setLength(0);
                        }
                        tokens.add(new Token(Token.Type.PIPE, "|"));
                    } else if (c == '>') {
                        if (currentWord.length() > 0 && !currentWord.toString().equals("2")) {
                            addToken(tokens, currentWord.toString());
                            currentWord.setLength(0);
                        }
                        if (i + 1 < input.length() && input.charAt(i + 1) == '>') {
                            if (currentWord.toString().equals("2")) {
                                currentWord.setLength(0);
                                tokens.add(new Token(Token.Type.REDIRECT_ERR_APPEND, "2>>"));
                            } else {
                                tokens.add(new Token(Token.Type.REDIRECT_APPEND, ">>"));
                            }
                            i++;
                        } else {
                            if (currentWord.toString().equals("2")) {
                                currentWord.setLength(0);
                                tokens.add(new Token(Token.Type.REDIRECT_ERR, "2>"));
                            } else {
                                tokens.add(new Token(Token.Type.REDIRECT_OUT, ">"));
                            }
                        }
                    } else if (c == '<') {
                        if (currentWord.length() > 0) {
                            addToken(tokens, currentWord.toString());
                            currentWord.setLength(0);
                        }
                        tokens.add(new Token(Token.Type.REDIRECT_IN, "<"));
                    } else if (c == '&') {
                        if (currentWord.length() > 0) {
                            addToken(tokens, currentWord.toString());
                            currentWord.setLength(0);
                        }
                        tokens.add(new Token(Token.Type.BACKGROUND, "&"));
                    } else if (c == '$') {
                        // Very simple parameter expansion, could be improved
                        int end = i + 1;
                        while (end < input.length() && (Character.isLetterOrDigit(input.charAt(end)) || input.charAt(end) == '_')) {
                            end++;
                        }
                        String varName = input.substring(i + 1, end);
                        currentWord.append(env.get(varName));
                        i = end - 1;
                    } else {
                        currentWord.append(c);
                    }
                    break;
                case SINGLE_QUOTE:
                    if (c == '\'') {
                        state = State.NORMAL;
                    } else {
                        currentWord.append(c);
                    }
                    break;
                case DOUBLE_QUOTE:
                    if (c == '\\') {
                        state = State.ESCAPED_IN_DQ;
                    } else if (c == '"') {
                        state = State.NORMAL;
                    } else if (c == '$') {
                        int end = i + 1;
                        while (end < input.length() && (Character.isLetterOrDigit(input.charAt(end)) || input.charAt(end) == '_')) {
                            end++;
                        }
                        String varName = input.substring(i + 1, end);
                        currentWord.append(env.get(varName));
                        i = end - 1;
                    } else {
                        currentWord.append(c);
                    }
                    break;
                case ESCAPED:
                    currentWord.append(c);
                    state = State.NORMAL;
                    break;
                case ESCAPED_IN_DQ:
                    if (c == '$' || c == '"' || c == '\\' || c == '\n') {
                        currentWord.append(c);
                    } else {
                        currentWord.append('\\').append(c);
                    }
                    state = State.DOUBLE_QUOTE;
                    break;
            }
        }

        if (currentWord.length() > 0) {
            addToken(tokens, currentWord.toString());
        }

        return tokens;
    }

    private static void addToken(List<Token> tokens, String value) {
        tokens.add(new Token(Token.Type.WORD, value));
    }
}
