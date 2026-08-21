package io.github.bvfnbk.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.github.bvfnbk.util.Fn.pairOf;
import static io.github.bvfnbk.util.Fn.streamOf;

public class SystemEnvironment {
    private static final Logger LOGGER = LoggerFactory.getLogger(SystemEnvironment.class);

    private SystemEnvironment() {
    }

    public static void printEnv() {
        streamOf(
                pairOf("Operating System", "os.name"),
                pairOf("Java Version", "java.version"),
                pairOf("User Directory", "user.dir")
        ).map(pair ->
                pairOf(
                        pair.getLeft(),
                        System.getProperty(pair.getRight())
                )
        ).forEach(pair ->
                LOGGER.info("{}: {}", pair.getLeft(), pair.getRight())
        );
    }
}
