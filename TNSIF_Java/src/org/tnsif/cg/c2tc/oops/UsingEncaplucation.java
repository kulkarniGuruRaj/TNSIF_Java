package org.tnsif.cg.c2tc.oops;
class Employee1
{
	private String name;
	private int employeeid;
	private double salary;
	/**
	 * @return the name
	 */
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	
	/**
	 * @return the employeeid
	 */
	public void setEmployeeid(int employeeid) {
		this.employeeid = employeeid;
	}
	public int getEmployeeid() {
		return employeeid;
	}
	/**
	 * @param employeeid the employeeid to set
	 */
	
	/**
	 * @return the salary
	 */
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getSalary() {
		return salary;
	}
	/**
	 * @param salary the salary to set
	 */
	
	

}

public class UsingEncaplucation {

	public static void main(String[] args) {
	
		Employee1 emp=new Employee1();
		emp.setName("Gandhi");
		emp.setEmployeeid(139);
		emp.setSalary(10000);
		
		System.out.println("Employee id: "+emp.getEmployeeid());
		System.out.println("Employee Name:"+emp.getName());
		System.out.println("Employee Salary: "+emp.getSalary());
	}

}
