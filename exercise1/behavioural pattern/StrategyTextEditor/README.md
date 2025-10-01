
# Strategy Pattern: Text Editor

## Overview
This project demonstrates the Strategy behavioral design pattern using a text editor that allows users to choose different text formatting strategies.

## Structure
- `TextEditor.java`: Context class that uses a formatting strategy.
- `TextFormatStrategy.java`: Strategy interface.
- `UpperCaseStrategy.java`, `LowerCaseStrategy.java`, `CapitalizeStrategy.java`: Concrete strategies.
- `Main.java`: Entry point for running the program.

## How it works
- User enters text and selects a formatting strategy.
- The editor applies the chosen strategy to the input text.
- Logging and exception handling are implemented for robustness.

## Sample Input/Output
```
Enter text: hello world
Choose format: 1. Uppercase 2. Lowercase 3. Capitalize
1
Formatted Text: HELLO WORLD

Enter text: java programming
Choose format: 3
Formatted Text: Java Programming
```

## Code Walkthrough
1. Start the program (`Main.java`).
2. User enters text and selects a formatting option.
3. The editor sets the corresponding strategy.
4. The strategy formats the text and displays the result.

## Best Practices
- Each class is in a separate file.
- Logging is used for key actions and errors.
- Input validation ensures non-empty text.
- Exception handling prevents crashes.
