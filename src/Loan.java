import java.time.LocalDate;
// Represents a loan of a book to a member, including loan date, return date, and fine.
public class Loan {
    private final String id;
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private LocalDate returnDate;
    private double fine;

    public Loan(String id, Book book, Member member) {
        this.id = id; this.book = book; this.member = member;
        this.loanDate = LocalDate.now();
    }
    public String getId() { return id; }
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getFine() { return fine; }
    public void close(LocalDate date, double fine) { this.returnDate = date; this.fine = fine; }
    public boolean isActive() { return returnDate == null; }
}
