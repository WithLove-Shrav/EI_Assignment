package SmartHomeFactory.src;

import java.util.*;
import java.util.logging.*;

public class SmartHomeApp {
    private static final Logger logger = Logger.getLogger(SmartHomeApp.class.getName());
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Device> devices = new ArrayList<>();

    public static void main(String[] args) {
        logger.info("Smart Home Factory Application Started.");
        boolean running = true;
        while (running) {
            try {
                showMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        addDevice();
                        break;
                    case "2":
                        listDevices();
                        break;
                    case "3":
                        performDeviceAction();
                        break;
                    case "4":
                        logger.info("Exiting application.");
                        running = false;
                        break;
                    default:
                        logger.warning("Invalid menu choice: " + choice);
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception ex) {
                logger.log(Level.SEVERE, "Error in main loop", ex);
                System.out.println("An error occurred: " + ex.getMessage());
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nSmart Home Menu:");
        System.out.println("1. Add device");
        System.out.println("2. List devices");
        System.out.println("3. Perform device action");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addDevice() {
        System.out.print("Enter device type (Light/Thermostat/Camera): ");
        String type = scanner.nextLine().trim();
        try {
            Device device = DeviceFactory.createDevice(type);
            devices.add(device);
            logger.info("Device added: " + device.getDeviceType());
            System.out.println("Device added: " + device.getDeviceType());
        } catch (IllegalArgumentException ex) {
            logger.warning("Failed to add device: " + ex.getMessage());
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void listDevices() {
        System.out.println("Current devices:");
        if (devices.isEmpty()) {
            System.out.println("No devices added.");
        } else {
            for (Device device : devices) {
                System.out.println("- " + device.getDeviceType());
            }
        }
    }

    private static void performDeviceAction() {
        if (devices.isEmpty()) {
            System.out.println("No devices to perform actions on.");
            return;
        }
        System.out.println("Select device by number:");
        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". " + devices.get(i).getDeviceType());
        }
        System.out.print("Enter device number: ");
        String input = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(input) - 1;
            if (idx < 0 || idx >= devices.size()) {
                throw new IndexOutOfBoundsException("Invalid device number.");
            }
            devices.get(idx).performAction();
            System.out.println("Action performed for " + devices.get(idx).getDeviceType());
        } catch (Exception ex) {
            logger.warning("Failed to perform device action: " + ex.getMessage());
            System.out.println("Error: " + ex.getMessage());
        }
    }
}