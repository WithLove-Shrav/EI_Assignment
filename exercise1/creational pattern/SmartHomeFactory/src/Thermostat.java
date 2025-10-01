package SmartHomeFactory.src;

import java.util.logging.Logger;

public class Thermostat implements Device {
    private static final Logger logger = Logger.getLogger(Thermostat.class.getName());

    @Override
    public String getDeviceType() {
        return "Thermostat";
    }

    @Override
    public void performAction() {
        logger.info("Thermostat is set to 22°C.");
    }
}