package com.aladdin.coursems.util;

public class IDGenerator {

    public static String normalizeString(String input) {
        if (input == null) {
            return null;
        }

        String cleaned = input.replaceAll("[^a-zA-Z0-9\\s]", "");

        String hyphenated = cleaned.trim().replaceAll("\\s+", "-");

        String lowercased = hyphenated.toLowerCase();

        return lowercased.length() > 128
                ? lowercased.substring(0, 128)
                : lowercased;
    }
}
