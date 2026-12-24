// Represents a book in the library with an ID, title, author, and availability status.
public class Book {
    private final String id;
    private String title;
    private String author;
    private boolean available;

    public Book(String id, String title, String author) {
        this.id = id; this.title = title; this.author = author; this.available = true;
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    @Override public String toString() {
        return String.format("%-6s | %-28s | %-20s | %s", id, title, author,
                available ? "Available" : "On loan");
    }
}
