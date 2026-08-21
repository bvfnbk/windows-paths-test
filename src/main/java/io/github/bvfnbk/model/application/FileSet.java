package io.github.bvfnbk.model.application;

import java.util.stream.Stream;

import static io.github.bvfnbk.Main.APPLICATION_NAME;
import static io.github.bvfnbk.util.Fn.path;
import static io.github.bvfnbk.util.Fn.streamOf;

public record FileSet(File configurationFile) {
    public FileSet(Directories directories) {
        this(new File(
                "myapp.properties",
                "/fixture/etc/myapp/myapp.properties",
                directories.base().resolve(path("etc", APPLICATION_NAME, "myapp.properties"))
        ));
    }


    public Stream<File> all() {
        return streamOf(configurationFile);
    }
}
