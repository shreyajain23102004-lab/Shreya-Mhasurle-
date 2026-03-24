package com.de.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.de.daoImpl.EmployeeDaoImpl;
import com.de.pojo.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EditEmployee")

public class EditEmployee extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		EmployeeDaoImpl edi = new EmployeeDaoImpl();
		resp.setContentType("text/html");
		PrintWriter out=resp.getWriter();
		String employeeId=req.getParameter("id");
		int id=Integer.parseInt(employeeId);
		
		Employee e = edi.displayEmployeeById(id);
		
		out.print("<html>");
		out.print("<head>");
		out.print("<title>Edit Employee</title>");
		out.print("<link rel = 'stylesheet' href='main.css'>");
		out.print("<link rel='stylesheet' href='addEmployee.css'>");
		out.print("</head>");
		
		out.print("<body>");
		out.print("<div id='header-container'></div>");
		out.print("<main>");
		out.print("<div class='addEmployeeBack'>");
		out.print("<a href='Admin.html'>");
		out.print("<i class='bx bx-arrow-back'></i>");
		out.print("</a>");
		out.print("</div>");
		
		out.print("<div class='add-employee'>");
		out.println("<h1>Update Employee</h1>");
		out.print("<form action='EditEmployee2' method='post'>");
		
		out.print("<table>");
		out.print("<tr><td></td><td><input type='hidden' name='id' value='"+e.getId()+"'/></td></tr>");
		out.print("<tr><td>Name:</td><td><input type='text' name='name' value='"+e.getName()+"'/></td></tr>");
		out.print("<tr><td>Date of Birth:</td><td><input type='date' name='DOB' value='"+e.getDOB()+"'/></td></tr>");
		out.print("<tr><td>Contact Number:</td><td><input type='number' name='contactno' value='"+e.getContactno()+"'></td></tr>");
		out.print("<tr><td>Email:</td><td><input type='email' name='email' value='"+e.getEmail()+"'/></td></tr>");
		out.print("<tr><td>Salary:</td><td><input type='number' name='salary' value='"+e.getSalary()+"'/></td></tr>");
		out.print(" <tr><td>Address:</td><td><input type='text' name='address' value='"+e.getAddress()+"'/></td></tr>");
		out.print("<tr><td>Date of Joining:</td><td><input type='date' name='DOJ' value='"+e.getDOJ()+"'/></td></tr>");
		out.print(" <tr><td>Designation:</td><td><input type='text' name='designation' value='"+e.getDesignation()+"'/></td></tr>");
		out.print("<tr><td colspan='2'><input type='submit' value='Edit &amp; Save '/></td></tr>");
		out.print("</table>");
		
		out.print("</form>");		
		out.print("</div>");
		out.print("</main>");
		
		out.print("<div id='footer-container'></div>");
		out.print("<script src='index.js'></script>");
		
		out.print("</body>");
		out.print("</html>");
		out.close();
	}
}
