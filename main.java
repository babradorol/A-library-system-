public class LibrarySystem {

    public static void main(String[] args) {

        Member member = new Member(124, "Rhyan", "rynn@mail.com", "097865432");
        Book book = new Book(1, "Titanic", "Oceans", true);
        Librarian librarian = new Librarian(1, "Maureen", "Mohh@mail.com", "09876890", "Admin");

        member.displayInfo();
        book.viewDetails();
        librarian.displayInfo();

        member.borrowItem();
        book.borrowItem();

        LoanTransaction transaction =
                new LoanTransaction(5001, member, book, "14 Feb 2026");

        transaction.viewTransactionDetails();
        transaction.completeReturn("20 Feb 2026");
    }
}