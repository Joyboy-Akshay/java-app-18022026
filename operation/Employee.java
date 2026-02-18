package com.codegnan.javaapp18022026.operation;

public class Employee implements Comparable {
	private int employeeId;
	
	private String employeeFirstName;
	private String employeeSecondName;
	
	@Override
	public int compareTo(Object o) {
		
		Employee currentEmployee=this;
		Employee otherEmployee=(Employee) o;
		
		/*if(currentEmployee.employeeId>otherEmployee.employeeId) {
			return 1;
		}else if(currentEmployee.employeeId<otherEmployee.employeeId) {
			return -1;
		}*/
		return currentEmployee.employeeFirstName.compareTo(otherEmployee.employeeFirstName);
	}
		
	
	
	public Employee() {
		
	}
	
	public Employee(int employeeId, String employeeFirstName, String employeeSecondName) {
		super();
		this.employeeId = employeeId;
		this.employeeFirstName = employeeFirstName;
		this.employeeSecondName = employeeSecondName;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeFirstName() {
		return employeeFirstName;
	}
	public void setEmployeeFirstName(String employeeFirstName) {
		this.employeeFirstName = employeeFirstName;
	}
	public String getEmployeeSecondName() {
		return employeeSecondName;
	}
	public void setEmployeeSecondName(String employeeSecondName) {
		this.employeeSecondName = employeeSecondName;
	}
	
	
}
