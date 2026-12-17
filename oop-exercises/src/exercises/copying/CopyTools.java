package exercises.copying;

public final class CopyTools {

    private CopyTools() {
    }

    public static boolean copyIsIndependent(Person original) {
        String before = original.getCity().getName();

        Person copy = original.deepCopy();

        copy.getCity().setName("CHANGED");

        return original.getCity().getName().equals(before);
    }
}
