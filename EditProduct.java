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

@WebServlet("/EditProduct")

public class EditProduct extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		ProductDaoImpl pdi = new ProductDaoImpl();
		resp.setContentType("text/html");
		PrintWriter out=resp.getWriter();
		String productId=req.getParameter("id");
		int id=Integer.parseInt(productId);
		
		Product p = pdi.displayProductById(id);
		
		out.print("<html>");
		out.print("<head>");
		out.print("<title>Edit Product</title>");
		out.print("<link rel = 'stylesheet' href='main.css'>");
		out.print("<link rel='stylesheet' href='addProduct.css'>");
		out.print("</head>");
		
		out.print("<body>");
		out.print("<div id='header-container'></div>");
		out.print("<main>");
		out.print("<div class='addProductBack'>");
		out.print("<a href='Admin.html'>");
		out.print("<i class='bx bx-arrow-back'></i>");
		out.print("</a>");
		out.print("</div>");
		
		out.print("<div class='add-product'>");
		out.println("<h1>Update Product</h1>");
		out.print("<form action='EditProduct2' method='post'>");
		
		out.print("<table>");
		out.print("<tr><td></td><td><input type='hidden' name='id' value='"+p.getId()+"'/></td></tr>");
		out.print("<tr><td>Name:</td><td><input type='text' name='pName' value='"+p.getpName()+"'/></td></tr>");
		out.print("<tr><td>Price:</td><td><input type='number' name='pPrice' value='"+p.getpPrice()+"'/></td></tr>");
		out.print("<tr><td>Category:</td><td><input type='text' name='pCategory' value='"+p.getpCategory()+"'/></td></tr>");
		out.print("<tr><td>Quantity:</td><td><input type='number' name='pQty' value='"+p.getpQty()+"'/></td></tr>");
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
