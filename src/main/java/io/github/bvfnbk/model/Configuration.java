package io.github.bvfnbk.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import static io.github.bvfnbk.util.Fn.listOf;
import static java.util.Optional.ofNullable;

public record Configuration(
        Path configPath,
        Path dataPath,
        Path cachePath,
        Path logsPath,
        Path tempPath
) {
    public static final String PROPERTY_CONFIG_PATH = "config.path";
    public static final String PROPERTY_DATA_PATH = "data.path";
    public static final String PROPERTY_CACHE_PATH = "cache.path";
    public static final String PROPERTY_LOGS_PATH = "logs.path";
    public static final String PROPERTY_TEMP_PATH = "temp.path";
    private static final Logger LOGGER = LoggerFactory.getLogger(Configuration.class);

    public static Configuration from(Properties properties) {
        return new Configuration(
                getPathProperty(properties, PROPERTY_CONFIG_PATH),
                getPathProperty(properties, PROPERTY_DATA_PATH),
                getPathProperty(properties, PROPERTY_CACHE_PATH),
                getPathProperty(properties, PROPERTY_LOGS_PATH),
                getPathProperty(properties, PROPERTY_TEMP_PATH)
        );
    }

    private static Path getPathProperty(Properties properties, String key) {
        return ofNullable(properties.getProperty(key))
                .map(Paths::get)
                .orElse(null);
    }

    public void printStatus() {
        listOf(
                describe("Configuration Path", configPath()),
                describe("Data Path", dataPath()),
                describe("Cache Path", cachePath()),
                describe("Logs Path", logsPath()),
                describe("Temp Path", tempPath())
        ).forEach(x -> LOGGER.info("{}", x));
    }

    public String describe(String name, Path value) {
        if (value == null) {
            return "%s is null.".formatted(name);
        }
        if (Files.isRegularFile(value)) {
            return "%s exists and is a regular file.".formatted(name);
        }
        if (Files.isDirectory(value)) {
            return "%s exists and is a directory.".formatted(name);
        }
        if (Files.exists(value)) {
            return "%s appears to exist but type is not supported.".formatted(name);
        }
        return "%s does not exist and type is not supported.".formatted(name);
    }
}
