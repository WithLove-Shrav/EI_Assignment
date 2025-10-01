
# Observer Pattern: Weather Station

## Overview
This project demonstrates the Observer behavioral design pattern using a weather station system. Multiple display units (observers) automatically update when weather data changes.

## Structure
- `WeatherStation.java`: The subject that notifies observers of changes.
- `WeatherObserver.java`: Observer interface.
- `TemperatureDisplay.java`, `HumidityDisplay.java`: Concrete observers.
- `Main.java`: Entry point for running the program.

## How it works
- The weather station maintains a list of observers.
- When weather data changes, all registered displays update automatically.
- Logging and exception handling are implemented for robustness.

## Sample Input/Output
```
Enter temperature: 25
Enter humidity: 60
Temperature Display: 25°C
Humidity Display: 60%

Enter temperature: 30
Enter humidity: 55
Temperature Display: 30°C
Humidity Display: 55%
```

## Code Walkthrough
1. Start the program (`Main.java`).
2. Add observers to the weather station.
3. User enters temperature and humidity values.
4. Weather station updates its data and notifies all observers.
5. Observers display the updated values.

## Best Practices
- Each class is in a separate file.
- Logging is used for key actions and errors.
- Input validation ensures realistic values.
- Exception handling prevents crashes.
