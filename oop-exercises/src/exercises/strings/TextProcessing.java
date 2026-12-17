package exercises.strings;

public final class TextProcessing {

    private TextProcessing() {
    }

    public static boolean isPalindrome(String word) {
        String text = word.toLowerCase();
        String reversed = new StringBuilder(text).reverse().toString();

        return text.equals(reversed);
    }

    public static int countVowels(String text) {
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));

            if ("aeiou".indexOf(c) >= 0) {
                count++;
            }
        }

        return count;
    }
}
