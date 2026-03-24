package com.de.dao;

import java.util.List;

import com.de.pojo.Product;

public interface ProductDao 
{
	int addProduct(Product p);
	
	int deleteProduct(int id);
	
	int updateProduct(Product p);
	
	List<Product> displayAllProduct();
	
	Product displayProductById(int id);
	
	Product displayProductByName(String name);
}
