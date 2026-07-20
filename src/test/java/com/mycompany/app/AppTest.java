package com.mycompany.app;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the App class.
 */
public class AppTest {

    /**
     * Verifies that app.properties is present on the classpath
     * and contains the expected keys after Maven resource filtering.
     */
    @Test
    public void testAppPropertiesLoaded() throws Exception {
        java.util.Properties props = new java.util.Properties();
        try (java.io.InputStream input = getClass().getClassLoader()
                .getResourceAsStream("app.properties")) {
            assertNotNull("app.properties should be on classpath", input);
            props.load(input);
        }
        assertFalse("app.name should not be empty",
                props.getProperty("app.name", "").isEmpty());
        assertFalse("app.version should not be empty",
                props.getProperty("app.version", "").isEmpty());
    }

    /** Smoke test — ensures main() runs without throwing. */
    @Test
    public void testMainRunsWithoutException() {
        App.main(new String[]{});
    }
}
