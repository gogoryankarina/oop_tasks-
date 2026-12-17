
package exercises.strings;

public final class StringsPredict {

    private StringsPredict() {
    }

    public static final String PREDICTION_1 = "true";
    public static final String PREDICTION_2 = "false";
    public static final String PREDICTION_3 = "true";
    public static final String PREDICTION_4 = "false";
    public static final String PREDICTION_5 = "true";

    public static final String[] PREDICTIONS = {
            PREDICTION_1,
            PREDICTION_2,
            PREDICTION_3,
            PREDICTION_4,
            PREDICTION_5
    };

    @SuppressWarnings({"StringEquality", "StringOperationCanBeSimplified"})
    public static boolean actual(int n) {
        String p = "ja";

        return switch (n) {
            case 1 -> {
                String a = "java";
                String b = "java";
                yield a == b;
            }
            case 2 -> new String("java") == "java";
            case 3 -> new String("java").equals("java");
            case 4 -> (p + "va") == "java";
            case 5 -> (p + "va").intern() == "java";
            default -> throw new IllegalArgumentException("n must be 1..5");
        };
    }
}
