package SmartHomeFactory.src;

import java.util.logging.Logger;

public class DeviceFactory {
    private static final Logger logger = Logger.getLogger(DeviceFactory.class.getName());

    public static Device createDevice(String type) throws IllegalArgumentException {
        switch (type.toLowerCase()) {
            case "light":
                return new Light();
            case "thermostat":
                return new Thermostat();
            case "camera":
                return new Camera();
            default:
                logger.warning("Unknown device type: " + type);
                throw new IllegalArgumentException("Invalid device type: " + type);
        }
    }
}