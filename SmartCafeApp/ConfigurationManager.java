// Singleton: Ensures only one instance of the configuration exists
public class ConfigurationManager {

    private static volatile ConfigurationManager instance;
    private final String appVersion = "1.0.0";
    private final String storeName = "Smart Cafe Central";

    // Private constructor prevents external instantiation
    private ConfigurationManager() {
        System.out.println("\n[SYSTEM] Initializing Configuration Manager (This should only happen once).");
    }

    // Global access method (Lazy initialization and thread-safe)
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            // Double-checked locking for thread-safety
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }
    
    // Getters for configuration
    public String getAppVersion() {
        return appVersion;
    }
    
    public String getStoreName() {
        return storeName;
    }
}