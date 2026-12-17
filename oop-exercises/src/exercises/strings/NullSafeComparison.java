package exercises.strings;

public final class NullSafeComparison {
    private NullSafeComparison() {
    }

    public static boolean safeEquals(String a, String b) {
        if (a == null || b == null) {
            return a == b;
        }

        return a.equals(b);
    }
}
