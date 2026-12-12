package com.studentmanagement.util;
public class Util {

    public static String toTitleCase(String str) {

        if (str == null || str.trim().isEmpty()) {
            return str;
        }

        String[] words = str.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            result.append(
                    word.substring(0, 1).toUpperCase()
                            + word.substring(1).toLowerCase()
                            + " "
            );
        }

        return result.toString().trim();
    }
}
