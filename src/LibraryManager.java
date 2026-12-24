import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

// Deliberately monolithic: manages books, members, loans, fines and notifications.
public class LibraryManager {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.getName());
    }
    // The following methods mix responsibilities of managing books, members, loans, and notifications, violating the Single Responsibility Principle (SRP).
    public void showBooks() {
        System.out.println("\n ID     | TITLE                        | AUTHOR               | STATUS");
        System.out.println("--------------------------------------------------------------------------");
        for (Book book : books) System.out.println(book);
    }
    public void showMembers() {
        for (Member member : members) System.out.println(member);
    }
    // The following methods mix responsibilities of managing loans and sending notifications, violating the Single Responsibility Principle (SRP).
    public void borrowBook(String memberId, String bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);
        if (member == null || book == null) {
            System.out.println("Member or book was not found."); return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is currently unavailable."); return;
        }
        book.setAvailable(false);
        Loan loan = new Loan("L" + (loans.size() + 1), book, member);
        loans.add(loan);
        System.out.println("Loan created successfully. Loan ID: " + loan.getId());
        // Notification responsibility is mixed into the manager.
        new Notification(member.getEmail(), "You borrowed: " + book.getTitle()).send();
    }
    public void returnBook(String loanId) {
        for (Loan loan : loans) {
            if (loan.getId().equalsIgnoreCase(loanId) && loan.isActive()) {
                long lateDays = Math.max(0, ChronoUnit.DAYS.between(
                        loan.getLoanDate().plusDays(14), LocalDate.now()));
                // Hard-coded fine rule makes extension difficult OCP issue.
                double fine = lateDays * 50.0;
                loan.close(LocalDate.now(), fine);
                loan.getBook().setAvailable(true);
                System.out.printf("Book returned. Fine: Rs. %.2f%n", fine);
                new Notification(loan.getMember().getEmail(),
                        "Returned: " + loan.getBook().getTitle() + ". Fine: Rs. " + fine).send();
                return;
            }
        }
        System.out.println("Active loan not found.");
    }
    public void showLoans() {
        System.out.println("\n LOAN ID | BOOK                 | MEMBER          | STATUS");
        System.out.println("--------------------------------------------------------------");
        for (Loan loan : loans) {
            System.out.printf("%-8s | %-20s | %-15s | %s%n", loan.getId(),
                    loan.getBook().getTitle(), loan.getMember().getName(),
                    loan.isActive() ? "ACTIVE" : "RETURNED");
        }
        if (loans.isEmpty()) System.out.println("No loans recorded.");
    }
    public String nextBookId() { return "B" + (books.size() + 1); }
    public String nextMemberId() { return "M" + (members.size() + 1); }
    private Book findBook(String id) {
        for (Book b : books) if (b.getId().equalsIgnoreCase(id)) return b;
        return null;
    }
    private Member findMember(String id) {
        for (Member m : members) if (m.getId().equalsIgnoreCase(id)) return m;
        return null;
    }
}
