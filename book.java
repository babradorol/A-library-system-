class Book extends LibraryItem implements Loanable {

    private String author;
    private boolean isAvailable;

    Book(int itemId, String title, String author, boolean isAvailable) {
        super(itemId, title);
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public void borrowItem() {
        isAvailable = false;
        System.out.println(title + " borrowed");
    }

    public void returnItem() {
        isAvailable = true;
        System.out.println(title + " returned");
    }

    public void viewDetails() {
        System.out.println("Book: " + title + " Author: " + author);
    }

    public static void main(String[] args) {
        Book b = new Book(1, "The promise", "Babra", true);
        b.viewDetails();
    }
}