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

@WebServlet("/EditProduct2")

public class EditProduct2 extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		String productid = req.getParameter("id");
		int id=Integer.parseInt(productid);
		
		String pName = req.getParameter("pName");
		double pPrice = Double.parseDouble(req.getParameter("pPrice"));
		String pCategory = req.getParameter("pCategory");
		int pQty = Integer.parseInt(req.getParameter("pQty"));
		
		Product p = new Product();
		p.setId(id);
		p.setpName(pName);
		p.setpPrice(pPrice);
		p.setpCategory(pCategory);
		p.setpQty(pQty);

		ProductDaoImpl pdi = new ProductDaoImpl();
		int status = pdi.updateProduct(p);
		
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
            out.println("text: 'Product details updated successfully.',");
            out.println("showConfirmButton: false,");
            out.println("timer: 3000");
            out.println("}).then(() => {");
            out.println("window.location.href = 'ViewProduct';"); // Redirect to view product page
            out.println("});");
        } else {
            // Error Alert
            out.println("Swal.fire({");
            out.println("icon: 'error',");
            out.println("title: 'Update Failed!',");
            out.println("text: 'Failed to update product details. Please try again.',");
            out.println("confirmButtonColor: '#d33'");
            out.println("}).then(() => {");
            out.println("window.location.href = 'AddProduct.html';"); // Redirect back to edit form
            out.println("});");
        }
        out.println("});");
        out.println("</script>");

        out.println("</body></html>");
        out.close();
    }

}