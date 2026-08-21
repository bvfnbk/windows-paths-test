package io.github.bvfnbk.util;

import java.util.Objects;
import java.util.function.Supplier;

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
}
