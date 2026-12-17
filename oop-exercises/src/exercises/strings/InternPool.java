package exercises.strings;

public final class InternPool {
    private InternPool() {
    }

    public static String canonical(String text) {
        return text.intern();
    }
}
