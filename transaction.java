class LoanTransaction {

    private int transactionId;
    private Member member;
    private Book book;
    private String borrowDate;
    private String returnDate;

    LoanTransaction(int transactionId, Member member, Book book, String borrowDate) {
        this.transactionId = transactionId;
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
    }

    public void completeReturn(String returnDate) {
        this.returnDate = returnDate;
        System.out.println("Return completed on " + returnDate);
    }

    public void viewTransactionDetails() {
        System.out.println("Transaction: " + transactionId);
        System.out.println("Borrow Date: " + borrowDate);
        System.out.println("Return Date: " + returnDate);
    }

    public static void main(String[] args) {
        Member m = new Member(1, "Diviniah", "diviniah@mail.com", "0712657809");
        Book b = new Book(1, "My wish", "Popsmoke", true);
        LoanTransaction t = new LoanTransaction(20009, m, b, "14 Feb");
        t.viewTransactionDetails();
    }
}