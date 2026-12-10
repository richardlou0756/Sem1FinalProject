package util;

public class Util {

    /**
     * converts a string to title case and cleans it up
     * @param str the given string
     * @return the cleaned up string in title case
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isBlank()) {
            return str;
        }

        String result = "";
        String[] words = str.trim().split(" ");

        for (String word : words) {
            if (!word.isEmpty()) {
                String first = word.substring(0, 1).toUpperCase();
                String rest = word.substring(1).toLowerCase();
                result = result + first + rest + " ";
            }
        }
        return result.trim();
    }
}
