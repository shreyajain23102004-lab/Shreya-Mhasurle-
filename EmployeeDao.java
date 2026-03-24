package com.de.dao;

import java.util.List;

import com.de.pojo.Employee;
import com.de.pojo.Product;

public interface EmployeeDao 
{
	
	int addEmployee(Employee e);
	
	int deleteEmployee(int id);
	
	int updateEmployee(Employee e);;
	
	List<Employee> displayAllEmployee();
	
	Employee displayEmployeeById(int id);
	
	List<Employee> displayEmployeeByName(String name);
}
