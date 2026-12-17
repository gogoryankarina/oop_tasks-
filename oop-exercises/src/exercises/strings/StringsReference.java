package exercises.strings;

public final class StringsReference {

    private StringsReference() {
    }

    public static boolean sameReference(String a, String b) {
        return a == b;
    }

    public static boolean sameText(String a, String b) {
        return java.util.Objects.equals(a, b);
    }

    public static String compare(String a, String b) {
        return "== : " + (a == b)
                + ", equals : " + java.util.Objects.equals(a, b);
    }

    public static String shout(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }

        return text.trim().toUpperCase() + "!";
    }
}
