# Decorator Pattern - Notification Service Enhancement

## Overview
This project demonstrates the Decorator structural design pattern by allowing dynamic enhancement of notification services (Email, SMS, Push) with features like logging, retry, and formatting.

## Sample Input/Output
```
Select Notification Type:
1. Email
2. SMS
3. Push
Enter choice: 1
Enter message: Hello World!
[LOG] Sending Email: Hello World!
[RETRY] Attempt 1...
Email sent successfully.
```

## Code Walkthrough
- Base notification services are decorated with additional features at runtime.
- Logging, retry, and formatting decorators can be stacked as needed.
- Defensive programming and robust error handling are implemented.

## How to Run
Compile and run `Main.java` in this folder. Follow the prompts to send notifications with enhanced features.
