import java.util.Scanner;

public class StringUtil {

    /**
     * Concatenates two strings into a single string.
     */
    public static String concat(String first, String second) {
        return first + second;
    }

    /**
     * Concatenates two integers and a string into a single string.
     */
    public static String concat(int first, int second, String third) {
        return first + second + third;
    }

    /**
     * Concatenates a string, an integer, and another string.
     */
    public static String concat(String first, int second, String third) {
        return first + second + third;
    }

    /**
     * Concatenates two strings with two integers in between.
     */
    public static String concat(String first, int second, int third, String fourth) {
        return first + second + third + fourth;
    }

    /**
     * Prints each word on a new line by splitting on whitespace using escape sequences.
     */
    public static void printNewLines(String line) {
        System.out.println(line.replace(" ", "\n"));
    }

    /**
     * Reverses the given string and returns the result.
     */
    public static String reverse(String line) {
        return new StringBuilder(line).reverse().toString();
    }

    /**
     * Counts how many times a token appears inside a given line.
     */
    public static int countSubString(String line, String token) {
        int count = 0;
        int index = 0;
        while ((index = line.indexOf(token, index)) != -1) {
            count++;
            index += token.length();
        }
        return count;
    }

    /**
     * Converts a string to uppercase using String.
     */
    public static String toUpperCase(String line) {
        return line.toUpperCase();
    }

    /**
     * Converts a StringBuilder's content to uppercase and returns it.
     */
    public static StringBuilder toUpperCase(StringBuilder line) {
        return new StringBuilder(line.toString().toUpperCase());
    }

    /**
     * Reads a string from the console and pads it with '*' up to length 20 if shorter.
     */
    public static String fill() {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        for (int i = line.length(); i < 20; i++) {
            line += "*";
        }
        System.out.println(line);
        return line;
    }

    /**
     * Removes all occurrences of 'a' from a string and returns the updated string.
     */
    public static String rem(String line) {
        return line.replace("a", "");
    }

    /**
     * Removes all occurrences of 'a' from a StringBuilder in place and returns it.
     */
    public static StringBuilder removeA(StringBuilder line) {
        for (int i = line.length() - 1; i >= 0; i--) {
            if (line.charAt(i) == 'a') {
                line.deleteCharAt(i);
            }
        }
        return line;
    }

    /**
     * Replaces all occurrences of 'a' with '*' in a string.
     */
    public static String repst(String line) {
        return line.replace("a", "*");
    }

    /**
     * Finds and returns the longest space-separated word in a string.
     */
    public static String longestWord(String line) {
        String[] words = line.split(" ");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    /**
     * Finds and returns the first index of the given substring or character string.
     */
    public static int findIndex(String line, String c) {
        return line.indexOf(c);
    }

    /**
     * Prints the substring of a String from index 0 up to index n inclusive.
     */
    public static void printSubLine(String line, int n) {
        System.out.println(line.substring(0, n + 1));
    }

    /**
     * Prints the substring of a StringBuilder from index 0 up to index n inclusive.
     */
    public static void printSubLine(StringBuilder line, int n) {
        System.out.println(line.substring(0, n + 1));
    }

    /**
     * Checks whether a string is neither null nor empty.
     */
    public static boolean checkString(String line) {
        return line != null && !line.isEmpty();
    }

    /**
     * Splits a sentence by commas and returns the longest part.
     */
    public static String longestPart(String line) {
        String[] parts = line.split(",");
        String longest = "";
        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.length() > longest.length()) {
                longest = trimmed;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        String text = "We are living in an yellow submarine. We don't  have anything";

        System.out.println(concat("hello", "world"));
        System.out.println(concat(1, 2, "hello"));
        System.out.println(concat("1", 2, "hello"));
        System.out.println(concat("hello", 1, 2, "world"));

        printNewLines("We are living in");
        System.out.println(reverse("sample"));
        System.out.println(countSubString(text, "in"));

        System.out.println(toUpperCase("hello world"));
        System.out.println(toUpperCase(new StringBuilder("hello world")));

        System.out.println(rem(text));
        System.out.println(removeA(new StringBuilder(text)));
        System.out.println(repst(text));
        System.out.println(longestWord(text));
        System.out.println(findIndex(text, "a"));

        printSubLine(text, 5);
        printSubLine(new StringBuilder(text), 5);

        System.out.println(checkString(text));
        System.out.println(longestPart("We, are, living, in an, yellow, submarine, We don't,  have anything"));
    }
}
