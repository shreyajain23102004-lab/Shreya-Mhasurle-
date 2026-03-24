package com.de.pojo;

public class Product 
{
	private int id, pQty;
	private String pName,pCategory;
	private double pPrice;
	
	public int getId() 
	{
		return id;
	}
	
	public void setId(int id) 
	{
		this.id = id;
	}
	
	public int getpQty() 
	{
		return pQty;
	}
	
	public void setpQty(int pQty)
	{
		this.pQty = pQty;
	}
	
	public String getpName() 
	{
		return pName;
	}
	
	public void setpName(String pName)
	{
		this.pName = pName;
	}
	
	public double getpPrice() 
	{
		return pPrice;
	}
	
	public void setpPrice(double pPrice) 
	{
		this.pPrice = pPrice;
	}
	
	public String getpCategory() 
	{
		return pCategory;
	}
	
	public void setpCategory(String pCategory) 
	{
		this.pCategory = pCategory;
	}
	
}
