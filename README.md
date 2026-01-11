# Java Threads and Processes Examples

## Overview
This repository contains a practical example demonstrating thread and process creation in Java.

## Files Included

1. **ThreadExample.java** - Basic thread creation by extending Thread class

## How to Run

### Prerequisites
- Java JDK 8 or higher
- VS Code with Java Extension Pack (optional)

### Compilation and Execution
```bash
# Compile
javac ThreadExample.java

# Run
java ThreadExample
```

## Key Concepts Demonstrated

### Threads
- **Thread Creation**: Two methods - extending Thread class vs implementing Runnable
- **Concurrency**: Multiple threads running simultaneously
- **Synchronization**: Preventing race conditions with synchronized methods
- **Thread Lifecycle**: start(), run(), join(), sleep()

### Processes
- **ProcessBuilder**: Creating new processes
- **Process Communication**: Reading process output
- **Exit Codes**: Monitoring process completion

## Learning Outcomes
- Understanding multithreading in Java
- Difference between threads and processes
- Thread synchronization techniques
- Process creation and management