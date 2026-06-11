# JavaShell

A custom Unix-like shell implemented completely in Java from scratch.

## Features Supported
- **REPL & Prompts**: Interactive read-eval-print loop.
- **Builtins**: `echo`, `exit`, `type`, `pwd`, `cd`, `history`, `jobs`, `declare`, `complete`.
- **Executable Execution**: Runs external programs via `$PATH`.
- **Lexer/Parser**: Handles single quotes, double quotes, and backslash escaping correctly.
- **Redirection**: Supports stdout (`>`), stderr (`2>`), append stdout (`>>`), and append stderr (`2>>`).
- **Pipelines**: Supports arbitrary piping (`|`) between builtins and external commands.
- **Job Control**: Run background jobs with `&`, check status with `jobs`.
- **History**: Up/Down arrow navigation, history persistence to `.jshell_history`.
- **Parameter Expansion**: Expands `$VAR` or `${VAR}` syntax.
- **Tab Completion**: Auto-completes builtins, `$PATH` executables, file paths, and supports custom programmable completions.

## Installation & Usage

### Prerequisites
- **Java**: JDK 8 or higher (JDK 11+ recommended).
- **Unix-like OS**: Linux or macOS (uses `stty` for raw terminal mode).

### Building and Running
The project includes a handy `run.sh` script that automatically compiles the Java files and launches the shell.

1. Ensure the run script is executable:
   ```bash
   chmod +x run.sh
   ```
2. Start the shell:
   ```bash
   ./run.sh
   ```

To exit the shell, type `exit` or press `Ctrl+C` / `Ctrl+D` (if supported depending on the terminal mode).
# BuildYourOwnShellJava
