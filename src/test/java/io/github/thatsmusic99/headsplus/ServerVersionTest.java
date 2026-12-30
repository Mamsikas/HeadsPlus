package io.github.thatsmusic99.headsplus;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServerVersionTest {
    @ParameterizedTest
    @CsvSource({
            "1.14.4-R0.1-SNAPSHOT, TOO_OLD",
            "1.15.1, TOO_OLD",
            "1.15.2-R0.1-SNAPSHOT, SUPPORTED",
            "1.21, SUPPORTED",
            "1.21.11-R0.1-SNAPSHOT, SUPPORTED",
            "1.21.12, NEWER",
            "1.22-R0.1-SNAPSHOT, NEWER",
            "26.1.2.build.66-stable, SUPPORTED",
            "26.2, SUPPORTED",
            "26.3, SUPPORTED",
            "26.3.build.278-stable, SUPPORTED",
            "26.3.1-R0.1-SNAPSHOT, SUPPORTED",
            "26.3-rc-3, SUPPORTED",
            "26.4.build.1-alpha, NEWER",
            "26.30, NEWER",
            "27.1, NEWER",
            "unknown, UNKNOWN",
            "26.3foo, UNKNOWN"
    })
    void checksBukkitVersions(String version, ServerVersion expected) {
        assertEquals(expected, ServerVersion.check(version));
    }
}
