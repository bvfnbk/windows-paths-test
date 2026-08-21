package io.github.bvfnbk;

import java.nio.file.Path;

public record TestEnvironment(Path base) {
    public static TestEnvironment create() {

    }
}
