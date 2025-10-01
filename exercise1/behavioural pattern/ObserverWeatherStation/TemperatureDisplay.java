package ObserverWeatherStation;

import java.util.logging.Logger;

public class TemperatureDisplay implements WeatherObserver {
    private static final Logger logger = Logger.getLogger(TemperatureDisplay.class.getName());

    @Override
    public void update(int temperature, int humidity) {
        logger.info("Temperature Display updated");
        System.out.println("Temperature Display: " + temperature + "°C");
    }
}
