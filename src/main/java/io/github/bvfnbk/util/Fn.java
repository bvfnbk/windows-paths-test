package io.github.bvfnbk.util;

import org.apache.commons.lang3.tuple.Pair;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Fn {

    private Fn() {
    }

    public static void require(boolean expression, Supplier<String> messageSupplier) {
        if (!expression) {
            throw new IllegalArgumentException(messageSupplier.get());
        }
    }

    public static void notNull(Object value, Supplier<String> messageSupplier) {
        require(Objects.nonNull(value), messageSupplier);
    }

    public static <T> List<T> listOf(T... items) {
        return List.of(items);
    }

    public static <T> Stream<T> streamOf(T... items) {
        return Stream.of(items);
    }

    public static <L, R> Pair<L, R> pairOf(L left, R right) {
        return Pair.of(left, right);
    }

    public static Path path(String path, String... segments) {
        return Paths.get(path, segments);
    }
}
