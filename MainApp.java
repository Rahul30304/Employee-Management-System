package myproject;

import java.util.Scanner;


public class MainApp {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        AdminDAO adminDAO = new AdminDAO();
	        EmployeeDAO empDAO = new EmployeeDAO();

	        System.out.println("1. Register Admin\n2. Login");
	        int choice = sc.nextInt();

	        if (choice == 1) {
	            adminDAO.registerAdmin();
	        } else if (choice == 2) {
	            if (adminDAO.loginAdmin()) {
	                while (true) {
	                    System.out.println("\n--- Employee Management ---");
	                    System.out.println("1. Add Employee");
	                    System.out.println("2. View Employees");
	                    System.out.println("3. Update Employee");
	                    System.out.println("4. Delete Employee");
	                    System.out.println("5. Exit");
	                    int option = sc.nextInt();

	                    switch (option) {
	                        case 1 -> empDAO.addEmployee();
	                        case 2 -> empDAO.viewEmployees();
	                        case 3 -> empDAO.updateEmployee(); // add this option in menu
	                        case 4 -> {
	                            System.out.print("Enter Employee ID to Delete: ");
	                            int empId = sc.nextInt();
	                            empDAO.deleteEmployee(empId);
	                        }
	                        case 5 -> System.exit(0);
	                        default -> System.out.println("Invalid Option!");
	                    }
	                }
	            }
	        }
	    }

}
