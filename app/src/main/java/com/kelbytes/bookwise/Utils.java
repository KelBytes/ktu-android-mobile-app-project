package com.kelbytes.bookwise;

public class Utils {
    public static String getFirstName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }
        return name.trim().split("\\s+")[0];
    }
}
