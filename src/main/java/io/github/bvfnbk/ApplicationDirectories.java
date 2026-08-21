package io.github.bvfnbk;

import io.github.bvfnbk.util.RecursiveDeleteVisitor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static io.github.bvfnbk.util.Fn.*;
import static java.nio.file.Files.isDirectory;
import static java.nio.file.Files.walkFileTree;

public record ApplicationDirectories(String name, Path base) {
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationDirectories.class);

    public ApplicationDirectories {
        notNull(name, () -> "Name cannot be null");
        notNull(base, () -> "Base path cannot be null");
        require(isDirectory(base), () ->
                "Base path %s does not exist/is a file rather than a directory.".formatted(base));
    }

    public static ApplicationDirectories create(String name, Path base) {
        LOGGER.info("Creating application directories for name: {}, base: {}", name, base);
        var applicationDirectories = new ApplicationDirectories(name, base);
        applicationDirectories.all().forEach(ApplicationDirectories::createApplicationDirectory);
        return applicationDirectories;
    }

    private static void createApplicationDirectory(Path path) {
        LOGGER.info("Creating directory: {}", path);
        try {
            Files.createDirectories(path);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to create directory: %s".formatted(path), e);
        }
    }

    public Path config() {
        return base.resolve("etc").resolve(name);
    }

    public Path data() {
        return base.resolve("var").resolve(name);
    }

    public Path logs() {
        return base.resolve("var").resolve("log").resolve(name);
    }

    public Path cache() {
        return base.resolve("var").resolve("cache").resolve(name);
    }

    public Path temp() {
        return base.resolve("tmp").resolve(name);
    }

    public Stream<Path> all() {
        return Stream.of(config(), data(), logs(), cache(), temp());
    }

    public void delete() throws IOException {
        LOGGER.info("Deleting application directories {}", this);
        walkFileTree(base(), new RecursiveDeleteVisitor());
    }
}
