public class Logger {
    // 1. Private static variable to hold our single instance
    private static Logger instance;

    // 2. Private constructor prevents other classes from using 'new Logger()'
    private Logger() {
        System.out.println("Logger Instance Created Successfully!");
    }

    // 3. Public static method to provide global access to the instance
    public static Logger getInstance() {
        // Create the instance only if it doesn't exist yet (Lazy Initialization)
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // A simple method to simulate logging
    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}