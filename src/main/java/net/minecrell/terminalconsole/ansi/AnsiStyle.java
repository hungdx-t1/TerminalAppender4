package net.minecrell.terminalconsole.ansi;

import org.apache.logging.log4j.Level;

@SuppressWarnings("unused")
public final class AnsiStyle {
    private AnsiStyle() {
        throw new UnsupportedOperationException("Utility class");
    }

    // Reset
    public static final String RESET = "\u001B[0m";
    public static final String RESET_FOREGROUND = "\u001B[39;0m";

    // Standard colors
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Text styles
    public static final String BOLD = "\u001B[1m";
    public static final String ITALIC = "\u001B[3m";
    public static final String UNDERLINE = "\u001B[4m";

    // Log levels
    public static final String ERROR = "\u001B[31;1m";
    public static final String WARN = "\u001B[33;1m";
    public static final String INFO = "\u001B[32;22m";
    public static final String TRACE = "\u001B[31;1m";
    public static final String FATAL = "\u001B[31;1m";
    public static final String TIME = "\u001B[36;1m";

    public static final String[] MINECRAFT_ANSI_CODES = new String[] {
            "\u001B[0;30m", // Black §0
            "\u001B[0;34m", // Dark Blue §1
            "\u001B[0;32m", // Dark Green §2
            "\u001B[0;36m", // Dark Aqua §3
            "\u001B[0;31m", // Dark Red §4
            "\u001B[0;35m", // Dark Purple §5
            "\u001B[0;33m", // Gold §6
            "\u001B[0;37m", // Gray §7
            "\u001B[0;30;1m",  // Dark Gray §8
            "\u001B[0;34;1m",  // Blue §9
            "\u001B[0;32;1m",  // Green §a
            "\u001B[0;36;1m",  // Aqua §b
            "\u001B[0;31;1m",  // Red §c
            "\u001B[0;35;1m",  // Light Purple §d
            "\u001B[0;33;1m",  // Yellow §e
            "\u001B[0;37;1m",  // White §f
            "\u001B[5m",       // Obfuscated §k
            "\u001B[21m",      // Bold §l
            "\u001B[9m",       // Strikethrough §m
            "\u001B[4m",       // Underline §n
            "\u001B[3m",       // Italic §o
            AnsiStyle.RESET,        // Reset §r
    };

    public static String getLevelStyle(Level level) {
        if (level == Level.FATAL || level == Level.ERROR) {
            return ERROR;
        }

        if (level == Level.WARN) {
            return WARN;
        }

        if (level == Level.INFO) {
            return INFO;
        }

        if (level == Level.DEBUG || level == Level.TRACE) {
            return TRACE;
        }

        return RESET;
    }
}