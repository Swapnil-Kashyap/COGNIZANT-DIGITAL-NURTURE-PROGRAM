public class Main {
    public static void main(String[] args) {
        // Request the logger instance twice
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Use them to log messages
        logger1.log("First message.");
        logger2.log("Second message.");

        System.out.println("\n--- Verification ---");
        // Verify they point to the exact same memory address
        if (logger1 == logger2) {
            System.out.println("SUCCESS: Both variables point to the SAME instance.");
            System.out.println("Logger1 HashCode: " + logger1.hashCode());
            System.out.println("Logger2 HashCode: " + logger2.hashCode());
        } else {
            System.out.println("FAILURE: Different instances exist.");
        }
    }
}
