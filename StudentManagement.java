import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) SQLException{

        Scanner sc = new Scanner(System.in);

        System.out.println("Please Enter the Username:");
        String username = sc.nextLine();

        System.out.println("Enter your PIN:");
        int pin = sc.nextInt();

        boolean temp = JDBC.checkUserAreNot(username, pin);

        if (temp) {

            System.out.println("WELCOME TO OUR HOSTEL! FIND STUDENT DETAILS HERE");

            while (true) {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Add Student");
                System.out.println("2. Update Student Name");
                System.out.println("3. Delete Student");
                System.out.println("4. View All Students");
                System.out.println("5. View One Student");
                System.out.println("6. Count Students");
                System.out.println("7. Change PIN");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Roll No: ");
                        int r = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String n = sc.nextLine();

                        System.out.print("Enter Address: ");
                        String a = sc.nextLine();

                        System.out.print("Enter Room No: ");
                        String room = sc.nextLine();

                        Student s = new Student(r, n, a, room);
                        JDBC.addStudent(s);
                        break;

                    case 2:
                        System.out.print("Enter Roll No to update: ");
                        int ur = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        JDBC.UpdateStudent(ur, newName);
                        break;

                    case 3:
                        System.out.print("Enter Roll No to delete: ");
                        int dr = sc.nextInt();

                        JDBC.deleteStudent(dr);
                        break;

                    case 4:
                        JDBC.viewStudents();
                        break;

                    case 5:
                        System.out.print("Enter Roll No: ");
                        int vr = sc.nextInt();

                        JDBC.viewOneStudent(vr);
                        break;

                    case 6:
                        JDBC.countStudents();
                        break;

                    case 7:
                        System.out.print("Enter new PIN: ");
                        int pin2 = sc.nextInt();

                        boolean changed = JDBC.changeuserPIN(username, pin2);

                        if (changed) {
                            System.out.println("PIN changed successfully!");
                        } else {
                            System.out.println("PIN change failed!");
                        }
                        break;

                    case 8:
                        System.out.println("Thank you! Exiting...");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            }

        } else {

            System.out.println("Invalid username or PIN!");
        }
    }
}