package com.codegnan.javaapp18022026.program;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

import com.codegnan.javaapp18022026.operation.Employee;

public class MainProgram {
	public static void main(String[] args) {
		
		Employee employee1 = new Employee(1,"akshay","chowdary");
		Employee employee2 = new Employee(2,"anujh","jhaa");
		Employee employee3 = new Employee(3,"hari","chandan");
		Employee employee4 = new Employee(4,"shaha","dath");
		Employee employee5 = new Employee(5,"mahesh","babu");
		
		/*LinkedHashSet<Employee> employeeList = new LinkedHashSet<Employee>();
		
		employeeList.add(employee1);
		employeeList.add(employee2);
		employeeList.add(employee3);
		employeeList.add(employee4);
		employeeList.add(employee5);
		
		
		
		for(Object ob :employeeList) {
			Employee employee= (Employee) ob;
			
			int employeeId = employee.getEmployeeId();
			String employeeFName=employee.getEmployeeFirstName();
			String employeeSName=employee.getEmployeeSecondName();
			
			System.out.println("Employee Id: "+employeeId);
			System.out.println("Employee First Name: "+employeeFName);
			System.out.println("Employee Second Name: "+employeeSName);
			System.out.println();
			
		}*/
		
		System.out.println();
		
		/*HashSet<Employee> employeeList = new HashSet<Employee>();
		
		employeeList.add(employee1);
		employeeList.add(employee2);
		employeeList.add(employee3);
		employeeList.add(employee4);
		employeeList.add(employee5);*/
		
		TreeSet<Employee> employeeList = new TreeSet<Employee>();
		
		employeeList.add(employee1);
		employeeList.add(employee2);
		employeeList.add(employee3);
		employeeList.add(employee4);
		employeeList.add(employee5);
		
		for(Object ob :employeeList) {
			Employee employee= (Employee) ob;
			
			int employeeId = employee.getEmployeeId();
			String employeeFName=employee.getEmployeeFirstName();
			String employeeSName=employee.getEmployeeSecondName();
			
			System.out.println("Employee Id: "+employeeId);
			System.out.println("Employee First Name: "+employeeFName);
			System.out.println("Employee Second Name: "+employeeSName);
			System.out.println();
			
		}
		
		
		
		
		
		
		
		
	}
}
