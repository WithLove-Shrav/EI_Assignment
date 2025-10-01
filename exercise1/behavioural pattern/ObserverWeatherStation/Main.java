package ObserverWeatherStation;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        station.addObserver(new TemperatureDisplay());
        station.addObserver(new HumidityDisplay());

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                try {
                    System.out.print("Enter temperature: ");
                    String tempInput = scanner.nextLine();
                    int temperature = Integer.parseInt(tempInput);
                    System.out.print("Enter humidity: ");
                    String humInput = scanner.nextLine();
                    int humidity = Integer.parseInt(humInput);
                    if (temperature < -100 || temperature > 100 || humidity < 0 || humidity > 100) {
                        System.out.println("Invalid input. Please enter realistic values.");
                        continue;
                    }
                    station.setWeatherData(temperature, humidity);
                } catch (NumberFormatException e) {
                    logger.warning("Invalid number format: " + e.getMessage());
                    System.out.println("Please enter valid numbers.");
                } catch (Exception e) {
                    logger.severe("Unexpected error: " + e.getMessage());
                    System.out.println("An error occurred. Please try again.");
                }
            }
        }
    }
}
