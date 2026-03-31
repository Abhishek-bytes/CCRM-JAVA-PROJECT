package edu.ccrm.config;

// DEMONSTRATES: Singleton Design Pattern (lazy initialization)
public class AppConfig {

    private static AppConfig instance;
    private final int maxCreditsPerSemester;

    // Private constructor to prevent instantiation
    private AppConfig() {
        // Default configuration values
        this.maxCreditsPerSemester = 18;
    }

    // Public method to provide access to the instance
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public int getMaxCreditsPerSemester() {
        return maxCreditsPerSemester;
    }
}

