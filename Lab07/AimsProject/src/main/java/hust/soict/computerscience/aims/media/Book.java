package hust.soict.computerscience.aims.media;
import java.util.ArrayList;

public class Book extends Media {
    private ArrayList<String> authors = new ArrayList<String>();
    private String content = "";

    public Book(String title) {
        super(title);
    }

    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }

    public Book(String title, String category, float cost, String content) {
        this(title, category, cost);
        this.content = (content == null) ? "" : content;
    }

    public String getContent() { return content; }

    // Number of tokens = number of whitespace-separated words
    public int getContentLength() {
        String trimmed = content.trim();
        return trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;
    }

    public void addAuthor(String authorName) {
        if (authorName == null || authorName.isBlank()) {
            System.out.println("Author name must not be empty.");
        } else if (authors.contains(authorName)) {
            System.out.println("Author \"" + authorName + "\" is already in the list.");
        } else {
            authors.add(authorName);
            System.out.println("Author \"" + authorName + "\" has been added.");
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.remove(authorName)) {
            System.out.println("Author \"" + authorName + "\" has been removed.");
        } else {
            System.out.println("Author \"" + authorName + "\" is not in the list.");
        }
    }

    @Override
    public String toString() {
        return 
            "Book - " + getTitle() + " - " + 
            getCategory() + " - " + 
            authors + " - " + 
            getContentLength() + " tokens: " + 
            String.format("%.2f", getCost()) + " $";
    }
}