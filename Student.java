public class Student {
    int id;
    String name;
    String standard;
    double fees;

    Student(int id, String name, String standard, double fees) {
        this.id = id;
        this.name = name;
        this.standard = standard;
        this.fees = fees;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Class: " + standard);
        System.out.println("Fees: " + fees);
    }
}
