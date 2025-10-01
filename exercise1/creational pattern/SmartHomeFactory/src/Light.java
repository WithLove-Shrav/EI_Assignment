package SmartHomeFactory.src;

import java.util.logging.Logger;

public class Light implements Device {
    private static final Logger logger = Logger.getLogger(Light.class.getName());

    @Override
    public String getDeviceType() {
        return "Light";
    }

    @Override
    public void performAction() {
        logger.info("Light is turned on.");
    }
}