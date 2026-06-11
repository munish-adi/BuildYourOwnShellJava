package com.jshell.parser;

public class Token {
    public enum Type {
        WORD, PIPE, REDIRECT_OUT, REDIRECT_IN, REDIRECT_APPEND,
        REDIRECT_ERR, REDIRECT_ERR_APPEND, BACKGROUND
    }

    public final Type type;
    public final String value;

    public Token(Type type, String value) {
        this.type = type;
        this.value = value;
    }

    @Override
    public String toString() {
        return type + "(" + value + ")";
    }
}
