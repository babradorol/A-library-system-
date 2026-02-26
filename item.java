abstract class LibraryItem {

    protected int itemId;
    protected String title;

    LibraryItem(int itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public abstract void viewDetails();

    public static void main(String[] args) {
        System.out.println("LibraryItem test");
    }
}