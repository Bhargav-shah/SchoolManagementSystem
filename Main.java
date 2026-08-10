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
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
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
                        // Update Student
                        System.out.print("Enter Student ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine(); // Consume newline
                       
                        System.out.print("Enter New Student Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Student Class: ");
                        String newStandard = sc.nextLine();

                        System.out.print("Enter New Student Fees: ");
                        double newFees = sc.nextDouble();

                        Student updatedStudent = new Student(updateId, newName, newStandard, newFees);
                        StudentDAO dao3 = new StudentDAO();
                        dao3.updateStudent(updatedStudent);
                        break;
                    case 4:
                        // Delete Student
                        System.out.print("Enter Student ID to delete: ");
                        int deleteId = sc.nextInt();

                        StudentDAO dao4 = new StudentDAO();
                        dao4.deleteStudent(deleteId);
                        break;
                        case 3:
                        System.out.println("Exiting the system. Goodbye!");
                        System.exit(0);
                     case 5:
                        System.out.println("Exiting the system. Goodbye!");
                        System.exit(0);
                     default:
                        System.out.println("Invalid choice! Please try again.");      
                }
            }
        }
}
