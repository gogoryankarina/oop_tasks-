package exercises.classes;

public final class BookActions {

    private BookActions() {
    }

    public static Book rename(Book book, String newTitle) {
        book.setTitle(newTitle);
        return book;
    }
}
