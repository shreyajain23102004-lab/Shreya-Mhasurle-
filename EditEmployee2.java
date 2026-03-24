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

@WebServlet("/EditEmployee2")

public class EditEmployee2 extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		String employeeid = req.getParameter("id");
		int id = Integer.parseInt(employeeid);
		
		String name = req.getParameter("name");
		String DOB = req.getParameter("DOB");
		long contactno = Long.parseLong(req.getParameter("contactno"));
		String email = req.getParameter("email");
		double salary = Double.parseDouble(req.getParameter("salary"));
		String address = req.getParameter("address");
		String DOJ = req.getParameter("DOJ");
		String designation = req.getParameter("designation");
		
		Employee e = new Employee();
		e.setId(id);
		e.setName(name);
		e.setDOB(DOB);
		e.setContactno(contactno);
		e.setEmail(email);
		e.setSalary(salary);
		e.setAddress(address);
		e.setDOJ(DOJ);
		e.setDesignation(designation);
		
		EmployeeDaoImpl edi = new EmployeeDaoImpl();
		int status = edi.updateEmployee(e);
		
		out.println("<html><head>");
        out.println("<script src='https://cdn.jsdelivr.net/npm/sweetalert2@11'></script>");
        out.println("</head><body>");

        out.println("<script>");
        out.println("document.addEventListener('DOMContentLoaded', function() {");
        if (status > 0) {
            // Success Alert
            out.println("Swal.fire({");
            out.println("icon: 'success',");
            out.println("title: 'Update Successful!',");
            out.println("text: 'Employee details updated successfully.',");
            out.println("showConfirmButton: false,");
            out.println("timer: 3000");
            out.println("}).then(() => {");
            out.println("window.location.href = 'ViewEmployee';"); // Redirect to view employee page
            out.println("});");
        } 
        
        else 
        {
            // Error Alert
            out.println("Swal.fire({");
            out.println("icon: 'error',");
            out.println("title: 'Update Failed!',");
            out.println("text: 'Failed to update employee details. Please try again.',");
            out.println("confirmButtonColor: '#d33'");
            out.println("}).then(() => {");
            out.println("window.location.href = 'AddEmployee.html';"); // Redirect back to edit form
            out.println("});");
        }
        
        out.println("});");
        out.println("</script>");

        out.println("</body></html>");
        out.close();
    }
}