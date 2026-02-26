class Librarian extends Person implements Manageable {

    private int employeeId;
    private String role;

    Librarian(int employeeId, String name, String email, String phoneNumber, String role) {
        super(name, email, phoneNumber);
        this.employeeId = employeeId;
        this.role = role;
    }

    public void addItem() {
        System.out.println("Item added by librarian");
    }

    public void removeItem() {
        System.out.println("Item removed by librarian");
    }

    public void displayInfo() {
        System.out.println("Librarian: " + getName() + " Role: " + role);
    }

    public static void main(String[] args) {
        Librarian l = new Librarian(1, "John", "john@mail.com", "5555", "Manager");
        l.displayInfo();
    }
}