package io.github.bvfnbk.model.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.function.UnaryOperator;

import static io.github.bvfnbk.util.Fn.notNull;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.nio.file.Files.writeString;

public record File(String fileName, String templateResource, Path target) {
    private static final Logger LOGGER = LoggerFactory.getLogger(File.class);

    public InputStream templateInputStream() throws IOException {
        LOGGER.info("Opening stream to template {}", templateResource);

        var resourceUrl = File.class.getResource(templateResource);
        notNull(
                resourceUrl,
                () -> "Resource %s not found".formatted(templateResource)
        );

        return resourceUrl.openStream();
    }

    public void copy(UnaryOperator<String> filter) throws IOException {
        LOGGER.info("Copying file {} to {}", templateResource, target);
        try (var inputStream = templateInputStream()) {
            var original = new String(inputStream.readAllBytes(), UTF_8);

            LOGGER.info("Original content:\n{}", original);
            LOGGER.info("Applying filter...");

            var modified = filter.apply(original);

            LOGGER.info("Modified content:\n {}", modified);
            writeString(
                    target,
                    modified,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.WRITE
            );
        }
    }
}
