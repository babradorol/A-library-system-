class Member extends Person implements Loanable {

    private int memberId;
    private String borrowedBook;

    Member(int memberId, String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
        this.memberId = memberId;
    }

    public void borrowItem() {
        borrowedBook = "Sample Book";
        System.out.println(getName() + " borrowed a book");
    }

    public void returnItem() {
        borrowedBook = "";
        System.out.println(getName() + " returned a book");
    }

    public void displayInfo() {
        System.out.println("Member: " + getName() + " ID: " + memberId);
    }

    public static void main(String[] args) {
        Member m = new Member(101, "Dorol", "dorol756@mail.com", "0706175123");
        m.displayInfo();
    }
}