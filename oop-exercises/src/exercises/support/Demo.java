
package exercises.support;

import java.util.function.Supplier;

public final class Demo {

    private Demo() {
    }

    public static void title(String text) {
        System.out.println();
        System.out.println("##### " + text);
    }

    public static void line(String text) {
        System.out.println(text);
    }

    public static void show(String label, Supplier<?> value) {
        System.out.println("  " + label + " = " + evaluate(value));
    }

    public static void expect(String label, Object expected, Supplier<?> actual) {
        String result = evaluate(actual);
        String status;

        if (result.startsWith("(TODO")) {
            status = "[TODO]";
        } else if (result.equals(String.valueOf(expected))) {
            status = "[OK]  ";
        } else {
            status = "[DIFF]";
        }

        System.out.println("  " + status + " " + label + " -> " + result
                + "   (սպասվող՝ " + expected + ")");
    }

    public static void expectThrows(String label, Class<? extends Throwable> type, Runnable action) {
        String status;
        String result;

        try {
            action.run();
            status = "[DIFF]";
            result = "ոչինչ չնետվեց";
        } catch (Throwable t) {
            if (CheckRunnerAccess.isTodo(t)) {
                status = "[TODO]";
                result = "(TODO — " + t.getMessage() + ")";
            } else if (type.isInstance(t)) {
                status = "[OK]  ";
                result = "նետվեց " + t.getClass().getSimpleName();
            } else {
                status = "[DIFF]";
                result = "նետվեց " + t.getClass().getSimpleName();
            }
        }

        System.out.println("  " + status + " " + label + " -> " + result
                + "   (սպասվող՝ " + type.getSimpleName() + ")");
    }

    private static String evaluate(Supplier<?> value) {
        try {
            return String.valueOf(value.get());
        } catch (Throwable t) {
            if (CheckRunnerAccess.isTodo(t)) {
                return "(TODO — " + t.getMessage() + ")";
            }

            return "(սխալ՝ " + t.getClass().getSimpleName() + ": " + t.getMessage() + ")";
        }
    }

    private static final class CheckRunnerAccess {

        static boolean isTodo(Throwable t) {
            return t instanceof UnsupportedOperationException
                    && t.getMessage() != null
                    && t.getMessage().startsWith("TODO");
        }
    }
}
