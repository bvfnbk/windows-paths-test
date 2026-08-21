package io.github.bvfnbk;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

import static java.nio.file.Files.createTempDirectory;

public record TestEnvironment(ApplicationDirectories applicationDirectories) {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestEnvironment.class);

    public static TestEnvironment create() throws IOException {
        LOGGER.info("Creating a new test environment.");

        var base = createTempDirectory("windows-paths-test_");

        LOGGER.info("Created temporary directory at {}", base);

        var applicationDirectories = ApplicationDirectories.create("myapp", base);

        LOGGER.info("Created application directories: {}", applicationDirectories);

        return new TestEnvironment(applicationDirectories);
    }

    public void delete() throws IOException {
        LOGGER.info("Deleting test environment {}", applicationDirectories);
        applicationDirectories.delete();
    }
}
