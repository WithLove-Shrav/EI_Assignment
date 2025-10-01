# BankLoggerSingleton

## Creational Pattern: Singleton

### Use Case
A banking system where all transactions and system events are logged using a centralized Logger implemented as a Singleton. Ensures only one logger instance exists throughout the application.

### Sample Input/Output
```
Bank Menu:
1. Deposit
2. Withdraw
3. Show balance
4. View logs
5. Exit
Enter your choice: 1
Enter deposit amount: 100
Deposited $100.0
Enter your choice: 2
Enter withdrawal amount: 50
Withdrew $50.0
Enter your choice: 3
Current balance: $50.0
Enter your choice: 4
Logs:
- Deposit $100.0 to Alice
- Withdraw $50.0 from Alice
Enter your choice: 5
Exiting application.
```

### Walkthrough
- The system uses a thread-safe `LoggerSingleton` for all logging operations.
- Each class (`LoggerSingleton`, `BankAccount`, `BankApp`) is in a separate file for clarity and maintainability.
- Robust exception handling and input validation are included at all levels.
- No hardcoded infinite loops; the program uses a controlled input loop.
- Defensive programming ensures robust error handling and user feedback.

### How to Run
1. Compile all Java files in `src`.
2. Run `BankApp`.
	 - Example (from project root):
		 ```
		 javac src/*.java
		 java -cp src BankLoggerSingleton.src.BankApp
		 ```

---
