#!/usr/bin/env bash

# Exit immediately if a command exits with a non-zero status
set -e

# Compile the project
echo "Compiling JavaShell..."
find src -name "*.java" > sources.txt
javac --release 25 -d bin @sources.txt
rm sources.txt

# Run the shell
# We disable canonical mode and echo temporarily if handled inside Java, 
# but our Java app will manage `stty` on its own.
echo "Starting JavaShell..."
java -cp bin com.jshell.Main
