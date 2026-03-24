package com.de.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.de.daoImpl.ProductDaoImpl;
import com.de.pojo.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewProduct")

public class ViewProduct extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		resp.setContentType("text/html");
		ProductDaoImpl pdi = new ProductDaoImpl();
		PrintWriter out = resp.getWriter();
		List<Product> al = new ArrayList<Product>();
		
		al = pdi.displayAllProduct();
		out.print("<html>");
		out.print("<head><title>Product List</title><link rel='stylesheet' href='addProduct.css'>");
		out.print("<link href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css' rel='stylesheet'>");
	    out.print("<link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>");
	    out.print("<link rel='stylesheet' href='main.css'>");
		out.print("<link rel='stylesheet' href='addProduct.css'>");
		out.print("</head>");
		
        out.print("<body>");
        out.print("<div id='header-container'></div>");
        out.print("<main>");
        out.print("<div class='header'>");
        out.print("<a href='AddProduct.html'>Add New Products</a>");
        out.print("<h1>Product List</h1>");
        out.print("</div>");


        out.print("<div class='producttable'>");
        out.print("<table class='table'>");

        out.print("<tr><th>Id</th><th>Name</th><th>Price</th><th>Category</th><th>Quantity</th><th>Edit</th><th>Delete</th></tr>");


        for (Product p : al) {
            out.print("<tr>");
            out.print("<td>" + p.getId() + "</td>");
            out.print("<td>" + p.getpName() + "</td>");
            out.print("<td>₹" + p.getpPrice() + "</td>");
            out.print("<td>" + p.getpCategory() + "</td>");
            out.print("<td>" + p.getpQty() + "</td>");
            out.print("<td><a href='EditProduct?id=" + p.getId() + "'><i class='bx bxs-edit'></i></a></td>");
            out.print("<td><a href='DeleteProduct?id=" + p.getId() + "' onclick=\"return confirm('Are you sure you want to delete this Product?');\">" + "<i class='bx bxs-trash'></i></a></td>");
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