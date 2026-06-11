package com.jshell.parser;

import java.util.ArrayList;
import java.util.List;

public class CommandNode {
    public final List<String> args = new ArrayList<>();
    public String redirectIn;
    public String redirectOut;
    public boolean appendOut;
    public String redirectErr;
    public boolean appendErr;
    
    public boolean isBackground;

    @Override
    public String toString() {
        return "CommandNode{" +
                "args=" + args +
                ", in='" + redirectIn + '\'' +
                ", out='" + redirectOut + '\'' +
                ", appendOut=" + appendOut +
                ", err='" + redirectErr + '\'' +
                ", appendErr=" + appendErr +
                ", bg=" + isBackground +
                '}';
    }
}
