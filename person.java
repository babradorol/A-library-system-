abstract class Person {

    private String name;
    private String email;
    private String phoneNumber;

    Person(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public abstract void displayInfo();

    public static void main(String[] args) {
        System.out.println("Person class test");
    }
}