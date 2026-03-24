package com.de.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.de.daoImpl.EmployeeDaoImpl;
import com.de.pojo.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewEmployee")

public class ViewEmployee extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
	resp.setContentType("text/html");
	EmployeeDaoImpl edi = new EmployeeDaoImpl();
	PrintWriter out = resp.getWriter();
	List<Employee> al = new ArrayList<Employee>();
	
	
	al = edi.displayAllEmployee();
	out.print("<html>");
	out.print("<head><title>Employee List</title><link rel='stylesheet' href='addEmployee.css'>");
	out.print("<link href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css' rel='stylesheet'>");
    out.print("<link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>");
    out.print("<link rel='stylesheet' href='main.css'>");
	out.print("<link rel='stylesheet' href='addEmployee.css'>");
	out.print("</head>");
	
	out.print("<body>");
    out.print("<div id='header-container'></div>");
    out.print("<main>");
    out.print("<div class='header'>");
    out.print("<a href='AddEmployee.html'>Add New Employee</a>");
    out.print("<h1>Employee List</h1>");
    out.print("</div>");
	
    out.print("<div class='employeetable'>");
    out.print("<table class='table'>");
    
    out.print("<tr><th>Id</th><th>Name</th><th>Date-of-Birth</th><th>Contact Number</th><th>Email Id</th><th>Salary</th><th>Address</th><th>Date-of-Joining</th><th>Designation</th><th>Edit</th><th>Delete</th></tr>");
    int serialNo = 1;

    for (Employee e : al) 
    {
    	out.print("<tr>");
    	out.print("<td>"+e.getId()+"</td>");
    	out.print("<td>"+ e.getName()+"</td>");
    	out.print("<td>" + e.getDOB()+"</td>");
    	out.print("<td>" + e.getContactno()+"</td>");
    	out.print("<td>" + e.getEmail()+"</td>");
    	out.print("<td>₹" + e.getSalary()+"</td>");
    	out.print("<td>" + e.getAddress()+"</td>");
    	out.print("<td>" + e.getDOJ()+"</td>");
    	out.print("<td>" + e.getDesignation()+"</td>");
    	out.print("<td><a href='EditEmployee?id="+e.getId()+"'><i class='bx bxs-edit'></i></a></td>");
    	out.print("<td><a href='DeleteEmployee?id=" + e.getId()+ "' onclick=\"return confirm('Are you sure you want to delete this Employee?');\">" + "<i class='bx bxs-trash'></i></a></td>");    	
    	out.print("</tr>");
	}
    	
    out.print("</table>");
    out.print("</div>");
    out.print("</main>");
    out.print("</br>");
    out.print("<div id='footer-container'></div>");
    out.print("<script src='index.js'></script>");
    out.print("</body>");
    out.print("</html>");
    out.close();
	
	}
}



