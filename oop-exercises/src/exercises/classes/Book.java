
package exercises.classes;

public class Book {

    public static final int LONG_BOOK_PAGES = 300;

    private static int createdCount = 0;

    private String title;
    private String author;
    private int pages;

    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        createdCount++;
    }

    public boolean isLong() {
        return pages >= LONG_BOOK_PAGES;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + pages + " pages)";
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public static int getCreatedCount() {
        return createdCount;
    }
}
