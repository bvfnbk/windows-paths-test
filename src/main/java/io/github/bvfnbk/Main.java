package io.github.bvfnbk;

import io.github.bvfnbk.model.TestEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class Main {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static final String APPLICATION_NAME = "myapp";

    public static void main(String[] args) throws IOException {
        TestEnvironment environment = null;
        try {
            environment = TestEnvironment.create();

            LOGGER.info("Test environment {} created", environment);


        } catch (IOException e) {
            LOGGER.error("Failed to create test environment", e);
        } finally {
            if (environment != null) {
                environment.delete();
            }
        }
    }
}