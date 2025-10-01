package BankLoggerSingleton.src;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggerSingleton {
    private static LoggerSingleton instance;
    private static final Logger sysLogger = Logger.getLogger(LoggerSingleton.class.getName());
    private final List<String> logs = new ArrayList<>();

    private LoggerSingleton() {}

    public static synchronized LoggerSingleton getInstance() {
        if (instance == null) {
            instance = new LoggerSingleton();
            sysLogger.info("LoggerSingleton instance created.");
        }
        return instance;
    }

    public void log(String message) {
        logs.add(message);
        sysLogger.info("Log added: " + message);
    }

    public List<String> getLogs() {
        return new ArrayList<>(logs);
    }
}
