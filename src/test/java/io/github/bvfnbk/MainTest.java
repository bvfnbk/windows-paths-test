package io.github.bvfnbk;

import io.github.bvfnbk.model.Configuration;
import io.github.bvfnbk.model.TestEnvironment;
import io.github.bvfnbk.util.SystemEnvironment;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;

class MainTest {

    private TestEnvironment environment;

    @BeforeEach
    void setUp() throws IOException {
        environment = TestEnvironment.create();
    }

    @AfterEach
    void tearDown() throws IOException {
        if (environment != null) {
            environment.delete();
        }
    }

    @Test
    void test() throws IOException {
        SystemEnvironment.printEnv();

        var target = environment.fileSet().configurationFile().target();

        try (var inputStream = Files.newInputStream(target)) {
            var content = inputStream.readAllBytes();

            var loadedString = new String(content, UTF_8);

            System.out.println(">>> Loaded String:");
            System.out.println(loadedString);
            System.out.println("<<<");

            var inMemoryInputStream = new ByteArrayInputStream(content);
            var properties = new Properties();
            properties.load(inMemoryInputStream);

            properties.forEach((key, value) ->
                    System.out.printf("Property: %s = %s%n", key, value)
            );

            assertThat(properties).isNotEmpty();

            var configuration = Configuration.from(properties);
            configuration.printStatus();
        }
    }
}