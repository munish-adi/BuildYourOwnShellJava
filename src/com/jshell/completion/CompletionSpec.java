package com.jshell.completion;

import java.util.List;

public interface CompletionSpec {
    List<String> getCompletions(String prefix);
}
