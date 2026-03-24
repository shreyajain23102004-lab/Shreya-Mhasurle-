package com.de.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.de.dao.ProductDao;
import com.de.pojo.Product;
import com.de.utility.DBUtility;

public class ProductDaoImpl implements ProductDao
{

	ResultSet rs;
	Connection conn;
	PreparedStatement ps;
	int status;
	Product p = new Product();
	List<Product> al = new ArrayList<>();
	String insertQuery,displayAllProductQuery,deleteProductQuery,updateProductQuery,displayProductByIdQuery,displayProductByNameQuery;	
	
	@Override
	public int addProduct(Product p) 
	{
		insertQuery = "insert into Product(pName,pPrice,pCategory,pQty) values(?,?,?,?)";
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(insertQuery);
			
			ps.setString(1,p.getpName());
			ps.setDouble(2,p.getpPrice());
			ps.setString(3, p.getpCategory());
			ps.setInt(4, p.getpQty());
			
			status = ps.executeUpdate();
			
			conn.close();
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return status;
	}
	

	@Override
	public int deleteProduct(int id) 
	{
		int status = 0;
		deleteProductQuery = "delete from Product where id=?";
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(deleteProductQuery);
			ps.setInt(1, id);
			
			status = ps.executeUpdate();
			
			conn.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return status;
	}


	@Override
	public int updateProduct(Product p) 
	{
		updateProductQuery = "update Product set pName=?,pPrice=?,pCategory=?,pQty=? where id=?";
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(updateProductQuery);
			
			ps.setString(1,p.getpName());
			ps.setDouble(2, p.getpPrice());
			ps.setString(3, p.getpCategory());
			ps.setInt(4, p.getpQty());
			ps.setInt(5, p.getId());
			
			status = ps.executeUpdate();
			
			conn.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return status;
	}

	@Override
	public List<Product> displayAllProduct() 
	{	
		displayAllProductQuery = "select * from Product";
		
		try {
			conn = DBUtility.establishConnection();
			ps = conn.prepareStatement(displayAllProductQuery);
			rs = ps.executeQuery();
			
			while(rs.next()) 
			{
				Product p = new Product();
				p.setId(rs.getInt("id"));
				p.setpName(rs.getString("pName"));
				p.setpPrice(rs.getDouble("pPrice"));
				p.setpCategory(rs.getString("pCategory"));
				p.setpQty(rs.getInt("pQty"));
				
				al.add(p);
			}
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}
		
		return al;
	}

	@Override
	public Product displayProductById(int id) 
	{	
		displayProductByIdQuery = "select * from Product where id=?";
		Product p = null;
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(displayProductByIdQuery);
			ps.setInt(1, id);
			
			rs = ps.executeQuery();
			
			if(rs.next())
			{
				p = new Product();
				
				p.setId(rs.getInt("id"));
				p.setpName(rs.getString("pName"));
				p.setpPrice(rs.getDouble("pPrice"));
				p.setpCategory(rs.getString("pCategory"));
				p.setpQty(rs.getInt("pQty"));
			}
			
			conn.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return p;
	}

	@Override
	public Product displayProductByName(String name) 
	{
		Product p = new Product();
		displayProductByNameQuery = "select * from Product where pName = ?";
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(displayProductByNameQuery);
			
			ps.setString(1, name);
			rs = ps.executeQuery();
			
			if(rs.next())
			{
				p = new Product();
				p.setId(rs.getInt("id"));
				p.setpName(rs.getString("pName"));
				p.setpPrice(rs.getDouble("pPrice"));
				p.setpCategory(rs.getString("pCategory"));
				p.setpQty(rs.getInt("pQty"));
			}
			conn.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return p;
	}

}













