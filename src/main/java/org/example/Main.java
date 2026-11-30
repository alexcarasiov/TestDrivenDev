package org.example;


import java.io.StringReader;

public class Main {

    static void main() {
        isPalindrome("Otto");
    }

    public static int sum(int x, int y) {
        return  x + y;
    }

    public static boolean isEvent(int number) {
        return  number % 2 == 0;
    }

    public static Character getFirstCharacter(String text) {
        return text.charAt(0);
    }

    public static String reverseString(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        String lowerInput = input.toLowerCase();
        String reversed = new StringBuilder(lowerInput).reverse().toString();
        return lowerInput.equals(reversed);
    }

    public static int countVowels(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        int count = 0;
        String lowerText = text.toLowerCase();
        for (int i = 0; i < lowerText.length(); i++) {
            char c = lowerText.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

}
