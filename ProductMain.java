package com.de.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.de.daoImpl.ProductDaoImpl;
import com.de.pojo.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ProductMain")

public class ProductMain extends HttpServlet 
{
	ProductDaoImpl pdi = new ProductDaoImpl();
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		String pName = req.getParameter("pName");
		double pPrice = Double.parseDouble(req.getParameter("pPrice"));
		String pCategory = req.getParameter("pCategory");
		int pQty = Integer.parseInt(req.getParameter("pQty"));
		
		Product p = new Product();
		p.setpName(pName);
		p.setpPrice(pPrice);
		p.setpCategory(pCategory);
		p.setpQty(pQty);
		
		int status = pdi.addProduct(p);
		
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
            out.println("text: 'Product added successfully!!',");
            out.println("showConfirmButton: false,");
            out.println("timer: 3000");
            out.println("}).then(() => {");
            out.println("window.location.href = 'ViewProduct';"); 
            out.println("});");
        } 
        
        else 
        {
            // Error Alert
            out.println("Swal.fire({");
            out.println("icon: 'error',");
            out.println("title: 'Update Failed!',");
            out.println("text: 'Product already exist.',");
            out.println("confirmButtonColor: '#d33'");
            out.println("}).then(() => {");
            out.println("window.location.href = 'AddProduct.html';"); 
            out.println("});");
        }
        
        out.println("});");
        out.println("</script>");

        out.println("</body></html>");
        out.close();
    }
}