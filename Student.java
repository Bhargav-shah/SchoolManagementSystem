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

      //Getters after creating the StudentDAO class
     // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStandard() {
        return standard;
    }

    public double getFees() {
        return fees;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Class: " + standard);
        System.out.println("Fees: " + fees);
    }
}
