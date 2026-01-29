package CaseStudy;

import java.util.Scanner;


//Assignment 2
//Write a program using encapsulation
//1.EmpId
//2.Name
//3.Salary

class Employee {
	
	private String name;
	private int EmpId;
	private double Salary;
	
	

	public void setEmployeeDetails(String name, int id, double salary) {
		this.name = name;
		this.EmpId = id;
		this.Salary = salary;
	}
	
	public void showEmpDetails() {
		System.out.println("Name of Employee: "+name);
		System.out.println("EmployeeId: "+EmpId);
	}
	
	public void salaryMessage() {
		System.out.println("Enter Password to Show Salary");
	}
	
	public void showSalary() {
		salaryMessage();
		Scanner sc = new Scanner(System.in);
		int val = sc.nextInt();
		int password = 123;
		if(val == password) {
			System.out.println("Your salary is: "+Salary);
		}
		sc.close();
	}
}

public class Encapsulation_Assignment_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee first = new Employee();
		first.setEmployeeDetails("Mike", 330, 20000);
		
		first.showEmpDetails();
		
		first.showSalary();

	}

}

