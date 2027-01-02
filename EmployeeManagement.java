package Employee;

import java.util.Scanner;

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Statement Update");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                Insert1.main(new String[]{});
                break;

            case 2:
                DisplayEmployee.main(new String[]{});
                break;

            case 3:
                UpdateEmployee.main(new String[]{});
                break;

            case 4:
                DeleteEmployee.main(new String[]{});
                break;

            case 5:
                SearchEmployee.main(new String[]{});
                break;

            case 6:
            	CallableEmployee.main(new String[]{});
                break;
                
            case 7:
                System.out.println("Thank You!");
                break;

            default:
                System.out.println("Invalid Choice");
        }

        } while (choice != 6);

        sc.close();
    }
}
