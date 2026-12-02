package org.tbee.sway.format;

import java.text.DecimalFormat;
import java.text.NumberFormat;

/**
 * Create the NumberFormats the way the application wants them, without having to override each format class.
 */
public class NumberFormats {

    /**
     * Grouping (the thousand separator) is used by default.
     * An application can turn it off, for example when identification numbers are shown in fields that are copied to other systems.
     */
    static public void setGroupingUsed(boolean value) {
        cGroupingUsed = value;
    }

    static public boolean isGroupingUsed() {
        return cGroupingUsed;
    }

    private static boolean cGroupingUsed = true;

    /**
     * Apply the standard settings to a NumberFormat that has just been created.
     * Always call this on a fresh instance: formats are mutable and are shared with the component using them.
     */
    static public NumberFormat configure(NumberFormat numberFormat) {
        numberFormat.setGroupingUsed(cGroupingUsed);
        return numberFormat;
    }

    /**
     * Return a format that parses the same notation, but always accepts group separators.
     * Turning the grouping off also stops the parser at the separator, so a value that is typed or pasted with them would be truncated silently.
     */
    static public NumberFormat newParseInstance(NumberFormat numberFormat) {
        if (numberFormat.isGroupingUsed() || !(numberFormat instanceof DecimalFormat)) {
            return numberFormat;
        }
        NumberFormat parseInstance = (NumberFormat) ((DecimalFormat) numberFormat).clone();
        parseInstance.setGroupingUsed(true);
        return parseInstance;
    }
}
