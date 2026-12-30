package io.github.thatsmusic99.headsplus;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

enum ServerVersion {
    TOO_OLD, SUPPORTED, NEWER, UNKNOWN;

    // Bukkit may append -R0.1-SNAPSHOT or Paper's .build.<number>-<channel>.
    private static final Pattern VERSION = Pattern.compile(
            "(\\d{1,3})\\.(\\d{1,3})(?:\\.(\\d{1,3}))?(?:\\.build\\.\\d+)?(?:-.*)?");

    static ServerVersion check(String version) {
        Matcher match = VERSION.matcher(version);
        if (!match.matches()) return UNKNOWN;

        int major = Integer.parseInt(match.group(1));
        int minor = Integer.parseInt(match.group(2));
        if (major == 1) {
            int patch = match.group(3) == null ? 0 : Integer.parseInt(match.group(3));
            if (minor < 15 || (minor == 15 && patch < 2)) return TOO_OLD;
            if (minor > 21 || (minor == 21 && patch > 11)) return NEWER;
            return SUPPORTED;
        }

        if (major > 26 || (major == 26 && minor > 3)) return NEWER;
        if (major == 26 && minor >= 1) return SUPPORTED;
        return UNKNOWN;
    }
}
