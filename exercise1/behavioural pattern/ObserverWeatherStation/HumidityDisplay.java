package ObserverWeatherStation;

import java.util.logging.Logger;

public class HumidityDisplay implements WeatherObserver {
    private static final Logger logger = Logger.getLogger(HumidityDisplay.class.getName());

    @Override
    public void update(int temperature, int humidity) {
        logger.info("Humidity Display updated");
        System.out.println("Humidity Display: " + humidity + "%");
    }
}
