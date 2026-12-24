import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        LibraryManager library = new LibraryManager();
        library.addBook(new Book("B1", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("B2", "Effective Java", "Joshua Bloch"));
        library.registerMember(new Member("M1", "Nethmi Perera", "nethmi@example.com", "STUDENT"));
        library.registerMember(new Member("M2", "Kasun Silva", "kasun@example.com", "REGULAR"));

        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║       LIBRARY MANAGEMENT - INITIAL DESIGN   ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║  1. View books       2. Add book             ║");
            System.out.println("║  3. Register member  4. Borrow book          ║");
            System.out.println("║  5. Return book      6. View loans           ║");
            System.out.println("║  7. View members     0. Exit                 ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.print("Select option: ");
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1" -> library.showBooks();
                case "2" -> {
                    System.out.print("Book title: "); String title = input.nextLine();
                    System.out.print("Author: "); String author = input.nextLine();
                    library.addBook(new Book(library.nextBookId(), title, author));
                }
                case "3" -> {
                    System.out.print("Member name: "); String name = input.nextLine();
                    System.out.print("Email: "); String email = input.nextLine();
                    System.out.print("Member type (STUDENT/REGULAR): "); String type = input.nextLine();
                    library.registerMember(new Member(library.nextMemberId(), name, email, type));
                }
                case "4" -> {
                    library.showBooks(); library.showMembers();
                    System.out.print("Member ID: "); String member = input.nextLine();
                    System.out.print("Book ID: "); String book = input.nextLine();
                    library.borrowBook(member, book);
                }
                case "5" -> {
                    library.showLoans();
                    System.out.print("Loan ID: "); library.returnBook(input.nextLine());
                }
                case "6" -> library.showLoans();
                case "7" -> library.showMembers();
                case "0" -> { System.out.println("Thank you. Goodbye!"); return; }
                default -> System.out.println("Invalid option. Try again.");
            }
            System.out.println("\nPress ENTER to continue...");
            input.nextLine();
        }
    }
}
