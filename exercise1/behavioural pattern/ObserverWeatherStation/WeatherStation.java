package ObserverWeatherStation;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class WeatherStation {
    private static final Logger logger = Logger.getLogger(WeatherStation.class.getName());
    private final List<WeatherObserver> observers = new ArrayList<>();
    private int temperature;
    private int humidity;

    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
        logger.info("Observer added: " + observer.getClass().getSimpleName());
    }

    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
        logger.info("Observer removed: " + observer.getClass().getSimpleName());
    }

    public void setWeatherData(int temperature, int humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        logger.info("Weather data updated: Temp=" + temperature + ", Humidity=" + humidity);
        notifyObservers();
    }

    private void notifyObservers() {
        for (WeatherObserver observer : observers) {
            try {
                observer.update(temperature, humidity);
            } catch (Exception e) {
                logger.severe("Error notifying observer: " + e.getMessage());
            }
        }
    }
}
