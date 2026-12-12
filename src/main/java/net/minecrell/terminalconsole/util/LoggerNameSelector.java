package net.minecrell.terminalconsole.util;

import org.apache.logging.log4j.core.pattern.PatternFormatter;

class LoggerNameSelector {
    private final String name;
    private final boolean isPackage;
    private final PatternFormatter[] formatters;

    LoggerNameSelector(String name, PatternFormatter[] formatters) {
        this.name = name;
        this.isPackage = name.endsWith(".");
        this.formatters = formatters;
    }

    PatternFormatter[] get() {
        return this.formatters;
    }

    boolean test(String s) {
        return this.isPackage ? s.startsWith(this.name) : s.equals(this.name);
    }
}
