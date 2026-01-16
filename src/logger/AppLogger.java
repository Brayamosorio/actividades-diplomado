m0package logger;

public class AppLogger {
    private static AppLogger instance;
    private static final String LOG_FILE = "app_logs.txt";
    
    private AppLogger() {
        System.out.println("AppLogger inicializado");
    }
    
    public static AppLogger getInstance() {
        if (instance == null) {
            instance = new AppLogger();
        }
        return instance;
    }
    
    public void log(String level, String message) {
        String timestamp = java.time.LocalDateTime.now().toString();
        String logEntry = "[" + timestamp + "] [" + level + "] " + message;
        System.out.println(logEntry);
        writeToFile(logEntry);
    }
    
    public void info(String message) {
        log("INFO", message);
    }
    
    public void error(String message) {
        log("ERROR", message);
    }
    
    public void debug(String message) {
        log("DEBUG", message);
    }
    
    private void writeToFile(String message) {
        try {
            java.io.FileWriter fw = new java.io.FileWriter(LOG_FILE, true);
            fw.write(message + "\n");
            fw.close();
        } catch (java.io.IOException e) {
            System.err.println("Error escribiendo en log: " + e.getMessage());
        }
    }
}
