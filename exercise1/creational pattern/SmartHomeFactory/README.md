# SmartHomeFactory

## Creational Pattern: Factory Method

### Use Case
A smart home system where new devices (Lights, Thermostats, Cameras) are created dynamically using a Factory Method. Each device type has its own creation logic and validation.

### Sample Input/Output
```
Smart Home Menu:
1. Add device
2. List devices
3. Perform device action
4. Exit
Enter your choice: 1
Enter device type (Light/Thermostat/Camera): Light
Device added: Light
Enter your choice: 1
Enter device type (Light/Thermostat/Camera): Thermostat
Device added: Thermostat
Enter your choice: 2
Current devices:
- Light
- Thermostat
Enter your choice: 3
Select device by number:
1. Light
2. Thermostat
Enter device number: 1
Action performed for Light
Enter your choice: 4
Exiting application.
```

### Walkthrough
- The system uses a `DeviceFactory` to create devices based on user input.
- Each device class (`Light`, `Thermostat`, `Camera`) is in a separate file for maintainability.
- Logging is implemented using Java's built-in logging framework.
- Exception handling and input validation are present at all levels.
- No hardcoded infinite loops; the program uses a controlled input loop.
- Defensive programming ensures robust error handling and user feedback.

### How to Run
1. Compile all Java files in `src`.
2. Run `SmartHomeApp`.
	 - Example (from project root):
		 ```
		 javac src/*.java
		 java -cp src SmartHomeFactory.src.SmartHomeApp
		 ```

---
