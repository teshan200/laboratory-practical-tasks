package com.mycompany.app;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Main application class demonstrating Maven project structure,
 * resource filtering, and executable JAR packaging.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("=== Hello World! ===");

        // Load app.properties filtered at build time by Maven with pom.xml values
        Properties props = new Properties();
        try (InputStream input = App.class.getClassLoader()
                .getResourceAsStream("app.properties")) {
            if (input != null) {
                props.load(input);
            } else {
                System.err.println("Warning: app.properties not found on classpath.");
            }
        } catch (IOException e) {
            System.err.println("Failed to load app.properties: " + e.getMessage());
        }

        String appName    = props.getProperty("app.name",    "N/A");
        String appVersion = props.getProperty("app.version", "N/A");

        System.out.println("App Name   : " + appName);
        System.out.println("App Version: " + appVersion);
    }
}
