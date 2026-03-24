package com.de.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.de.dao.EmployeeDao;
import com.de.pojo.Employee;
import com.de.utility.DBUtility;

public class EmployeeDaoImpl implements EmployeeDao
{
	ResultSet rs;
	Connection conn;
	PreparedStatement ps;
	int status;
	Employee e = new Employee();
	List<Employee> al = new ArrayList<>();
	String insertQuery,displayAllEmployeeQuery,deleteEmployeeQuery,updateEmployeeQuery,displayEmployeeByIdQuery,displayEmployeeByNameQuery;
	
	
	@Override
	public int addEmployee(Employee e) 
	{
		insertQuery = "insert into Employee(name,DOB,contactno,email,salary,address,DOJ,designation) values (?,?,?,?,?,?,?,?)";
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(insertQuery);
			
			ps.setString(1, e.getName());
			ps.setString(2,e.getDOB());
			ps.setLong(3, e.getContactno());
			ps.setString(4, e.getEmail());
			ps.setDouble(5,e.getSalary());
			ps.setString(6,e.getAddress());
			ps.setString(7, e.getDOJ());
			ps.setString(8, e.getDesignation());
			
			status = ps.executeUpdate();
			
			conn.close();
		} catch (Exception ex) {
			
			ex.printStackTrace();
		}
		return status;
	}

	@Override
	public int deleteEmployee(int id)
	{
		int status = 0;
		deleteEmployeeQuery = "delete from Employee where id=?";
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(deleteEmployeeQuery);
			ps.setInt(1, id);
			
			status = ps.executeUpdate();
			
			conn.close();
		} catch (ClassNotFoundException | SQLException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		
		return status;
	}
	
	@Override
	public int updateEmployee(Employee e)
	{
		updateEmployeeQuery = "update Employee set name=?,DOB=?,contactno=?,email=?,salary=?,address=?,DOJ=?,designation=? where id=?";
		int status = 0;
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(updateEmployeeQuery);
			
			ps.setString(1, e.getName());
			ps.setString(2,e.getDOB());
			ps.setLong(3, e.getContactno());
			ps.setString(4, e.getEmail());
			ps.setDouble(5,e.getSalary());
			ps.setString(6,e.getAddress());
			ps.setString(7, e.getDOJ());
			ps.setString(8,e.getDesignation());
			ps.setInt(9,e.getId());
			

			
			status = ps.executeUpdate();
			
			conn.close();
		} catch (ClassNotFoundException | SQLException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		} 
		return status;
	}


	@Override
	public List<Employee> displayAllEmployee() 
	{
		displayAllEmployeeQuery = "select * from Employee";
		
		try {
			conn = DBUtility.establishConnection();
			ps = conn.prepareStatement(displayAllEmployeeQuery);
			rs = ps.executeQuery();
			
			while(rs.next())
			{
				Employee e = new Employee();
				e.setId(rs.getInt("id"));
				e.setName(rs.getString("name"));
				e.setDOB(rs.getString("DOB"));
				e.setContactno(rs.getLong("contactno"));
				e.setEmail(rs.getString("email"));
				e.setSalary(rs.getDouble("salary"));
				e.setAddress(rs.getString("address"));
				e.setDOJ(rs.getString("DOJ"));
				e.setDesignation(rs.getString("designation"));

				
				al.add(e);
			}
		} catch (ClassNotFoundException | SQLException ex) {

			ex.printStackTrace();
		}
		
		return al;
	}

	@Override
	public Employee displayEmployeeById(int id) 
	{
		displayEmployeeByIdQuery = "select * from Employee where id=?";
		Employee e = null;
		
		try {
			conn = DBUtility.establishConnection();
			
			ps = conn.prepareStatement(displayEmployeeByIdQuery);
			ps.setInt(1, id);
			
			rs = ps.executeQuery();
			
			if(rs.next())
			{
				e = new Employee();
				
				e.setId(rs.getInt("id"));
				e.setName(rs.getString("name"));
				e.setDOB(rs.getString("DOB"));
				e.setContactno(rs.getLong("contactno"));
				e.setEmail(rs.getString("email"));
				e.setSalary(rs.getDouble("salary"));
				e.setAddress(rs.getString("address"));
				e.setDOJ(rs.getString("DOJ"));
				e.setDesignation(rs.getString("designation"));

			}
			
			conn.close();
		} catch (ClassNotFoundException | SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return e;
	}

	@Override
	public List<Employee> displayEmployeeByName(String name) 
	{
		displayEmployeeByNameQuery = "select * from Employee where name=?";
		
		try {
			conn = DBUtility.establishConnection();
			ps = conn.prepareStatement(displayEmployeeByNameQuery);
			ps.setString(1, name);
			rs = ps.executeQuery();
			
			while(rs.next())
			{
				Employee e1 = new Employee();
				e1.setId(rs.getInt("id"));
				e1.setName(rs.getString("name"));
				e1.setDOB(rs.getString("DOB"));
				e1.setContactno(rs.getLong("contactno"));
				e1.setEmail(rs.getString("email"));
				e1.setSalary(rs.getDouble("salary"));
				e1.setAddress(rs.getString("address"));
				e1.setDOJ(rs.getString("DOJ"));
				e1.setDesignation(rs.getString("designation"));
				
				al.add(e1);
			}
		} catch (ClassNotFoundException | SQLException ex) {

			ex.printStackTrace();
		}
		
		return al;
	}
}