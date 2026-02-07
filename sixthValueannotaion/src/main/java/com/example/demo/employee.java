package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class employee {
	
	int empId;
	String empName;
	int empSalary;
	Department dep;
	
	void work() {
		System.out.println("The work system has to be started...");
	}
	
	public void details() {
		System.out.println("Employee id: " + empId);
		System.out.println("Employee Name: " + empName);
		System.out.println("Employee Salary: " + empSalary);
		dep.ddetails();
	}
	
	public employee(@Value("${employee.empId}")int empId, 
					@Value("${employee.empName}")String empName, 
					@Value("${employee.empSalary}")int empSalary,
						Department dep) {
		this.empId = empId;
		this.empName  = empName;
		this.empSalary = empSalary;
		this.dep = dep;
	}

}
