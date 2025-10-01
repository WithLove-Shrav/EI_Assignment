package SmartHomeFactory.src;

import java.util.logging.Logger;

public class Camera implements Device {
    private static final Logger logger = Logger.getLogger(Camera.class.getName());

    @Override
    public String getDeviceType() {
        return "Camera";
    }

    @Override
    public void performAction() {
        logger.info("Camera is recording.");
    }
}