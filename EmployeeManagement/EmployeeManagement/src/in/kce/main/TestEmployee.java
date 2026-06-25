package in.kce.main;

import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		EmployeeService employeeService = new EmployeeService();

		System.out.println("Employee Management");
		System.out.println("1. Save Employee");
		System.out.println("2. Update Employee");
		System.out.println("3. Fetch one Employee");
		System.out.println("4. Fetch All Employee");
		System.out.println("5. Delete Employee");
		System.out.print("Enter your choice: ");

		int option = scanner.nextInt();

		switch (option) {
			case 1: {
				System.out.print("Enter Employee ID: ");
				int empId = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Enter Employee Name: ");
				String empName = scanner.nextLine();
				System.out.print("Enter Designation: ");
				String desig = scanner.nextLine();

				boolean result = employeeService.saveEmployee(empId, empName, desig);
				if (result) {
					System.out.println("Employee saved successfully!");
				} else {
					System.out.println("Failed to save employee!");
				}
				break;
			}
			case 2: {
				System.out.print("Enter Employee ID to update: ");
				int empId = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Enter New Employee Name: ");
				String empName = scanner.nextLine();
				System.out.print("Enter New Designation: ");
				String desig = scanner.nextLine();

				boolean result = employeeService.updateEmployee(empId, empName, desig);
				if (result) {
					System.out.println("Employee updated successfully!");
				} else {
					System.out.println("Failed to update employee!");
				}
				break;
			}
			case 3: {
				System.out.print("Enter Employee ID to fetch: ");
				String empId = scanner.next();

				Employee employee = employeeService.getEmployee(empId);
				if (employee != null) {
					System.out.println("Employee Details:");
					System.out.println("ID: " + employee.getEmpId());
					System.out.println("Name: " + employee.getEmpName());
					System.out.println("Designation: " + employee.getDesignation());
				} else {
					System.out.println("Employee not found!");
				}
				break;
			}
			case 4: {
				java.util.ArrayList<Employee> employees = employeeService.getAllEmployees();
				if (employees != null && !employees.isEmpty()) {
					System.out.println("All Employees:");
					for (Employee emp : employees) {
						System.out.println("ID: " + emp.getEmpId() + ", Name: " + emp.getEmpName() + ", Designation: " + emp.getDesignation());
					}
				} else {
					System.out.println("No employees found!");
				}
				break;
			}
			case 5: {
				System.out.print("Enter Employee ID to delete: ");
				String empId = scanner.next();

				boolean result = employeeService.deleteEmployee(empId);
				if (result) {
					System.out.println("Employee deleted successfully!");
				} else {
					System.out.println("Failed to delete employee!");
				}
				break;
			}
			default: {
				System.out.println("Invalid option! Please choose 1-5.");
				break;
			}
		}
		scanner.close();
	}
}