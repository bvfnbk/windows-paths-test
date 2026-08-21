package io.github.bvfnbk.model;

import io.github.bvfnbk.model.application.Directories;
import io.github.bvfnbk.model.application.FileSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.function.UnaryOperator;

import static io.github.bvfnbk.Main.APPLICATION_NAME;
import static java.nio.file.Files.createTempDirectory;

public record TestEnvironment(
        Directories directories,
        FileSet fileSet
) {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestEnvironment.class);

    public static TestEnvironment create() throws IOException {
        LOGGER.info("Creating a new test environment.");

        var base = createTempDirectory("windows-paths-test_");

        LOGGER.info("Created temporary directory at {}", base);

        var applicationDirectories = Directories.create(APPLICATION_NAME, base);

        LOGGER.info("Created application directories: {}", applicationDirectories);

        var applicationFiles = new FileSet(applicationDirectories);

        UnaryOperator<String> filter = original -> original.replace(
                "__FIXTURE_ROOT__",
                base.toString().replace("\\", "\\\\")
        );

        LOGGER.info("Copying application files...");

        applicationFiles.all().forEach(file -> {
            try {
                file.copy(filter);
            } catch (IOException e) {
                throw new IllegalStateException(
                        "Failed to copy/filter file resource %s".formatted(file.templateResource()),
                        e
                );
            }
        });


        return new TestEnvironment(applicationDirectories, applicationFiles);
    }

    public void delete() throws IOException {
        LOGGER.info("Deleting test environment {}", directories);
        directories.delete();
    }
}
