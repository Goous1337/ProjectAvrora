package config;

import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (in == null) throw new IllegalStateException("application.properties not found");
            PROPS.load(in);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private TestConfig() {
    }

    private static String value(String property, String environment, String fallback) {
        String env = System.getenv(environment);
        return env != null && !env.isBlank() ? env : PROPS.getProperty(property, fallback);
    }

    public static String baseUrl() {
        return value("base.url", "BASE_URL", "https://demoqa.com");
    }

    public static String apiUrl() {
        return value("api.url", "API_URL", baseUrl());
    }

    public static int timeoutMs() {
        return Integer.parseInt(value("timeout.ms", "TIMEOUT_MS", "15000"));
    }

    public static boolean logRequests() {
        return Boolean.parseBoolean(value("log.requests", "LOG_REQUESTS", "true"));
    }

    public static boolean headless() {
        return Boolean.parseBoolean(value("browser.headless", "BROWSER_HEADLESS", "true"));
    }
}
