import java.util.*;
import java.sql.Connection;

public class Main{

        public static void main(String[] args){
                try{
                        DBCOnnection.initializeDatabase(); //  Initialize the database and tables if they don't exist
                        Connection con = DBConnection.getConnection();

                        if (con != null) {
                                 System.out.println("✅ Database Connected Successfully!");
                        } 
                        // else {
                        //          System.out.println("❌ Database Connection Failed!");
                        // }

                        con.close();
                        } catch (Exception e) {
                                System.out.println("❌ Connection Error!");
                                e.printStackTrace(); // Print the stack trace for debugging This tells you:(What error occurred, Why it happened, Where it happened)
                                return; // Exit the program if the database connection fails
                        }

                }
            Scanner sc = new Scanner(System.in);

            while(true){
                System.out.println("\n====== School Management System======");
                System.out.println("1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch(choice){

                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Student Class: ");
                        String standerd = sc.nextLine();

                        System.out.print("Enter Student Fees: ");
                        double fees = sc.nextDouble();

                        Student s = new Student(id, name, standerd, fees);

                        System.out.println("\n Student Added Successfully!");
                        s.display();
                        break;
                    case 2:
                        // Display Students
                        // System.out.println("Feature to display students is not implemented yet.");

                         StudentDAO dao = new StudentDAO();
                         dao.addStudent(s);
                        // System.out.println("Displaying all students...");
                        
                        // You can implement logic to display all students here
                        break;
                    case 3:
                        System.out.println("Exiting the system. Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice! Please try again.");    
                }
            }
        }
}
