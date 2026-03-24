package com.de.pojo;

public class Employee 
{
	private int id;
	private double salary;
	private long contactno;

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	String name,DOB,email,address,DOJ,designation;
	
	public int getId() 
	{
		return id;
	}
	
	public void setId(int id) 
	{
		this.id = id;
	}
	
	public double getSalary() 
	{
		return salary;
	}
	
	public void setSalary(double salary) 
	{
		this.salary = salary;
	}
	
	public long getContactno() 
	{
		return contactno;
	}
	
	public void setContactno(long contactno) 
	{
		this.contactno = contactno;
	}
	
	public String getName() 
	{
		return name;
	}
	
	public void setName(String name) 
	{
		this.name = name;
	}
	
	public String getDOB() 
	{
		return DOB;
	}
	
	public void setDOB(String dOB) 
	{
		DOB = dOB;
	}
	
	public String getEmail() 
	{
		return email;
	}
	
	public void setEmail(String email) 
	{
		this.email = email;
	}
	
	public String getAddress() 
	{
		return address;
	}
	
	public void setAddress(String address) 
	{
		this.address = address;
	}
	
	public String getDOJ() 
	{
		return DOJ;
	}
	
	public void setDOJ(String dOJ) 
	{
		DOJ = dOJ;
	}
	
	public String getDesignation() {
		return designation;
	}
	
}