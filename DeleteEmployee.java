package com.de.controller;

import java.io.IOException;

import com.de.daoImpl.EmployeeDaoImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteEmployee")

public class DeleteEmployee extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		EmployeeDaoImpl edi = new EmployeeDaoImpl();
		String employeeId;
		employeeId = req.getParameter("id");
		int id = Integer.parseInt(employeeId);
		
		edi.deleteEmployee(id);
		resp.sendRedirect("ViewEmployee");
	}

}

