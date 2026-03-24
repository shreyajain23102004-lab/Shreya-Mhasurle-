package com.de.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.de.dao.EmpPwdDao;
import com.de.utility.DBUtility;

public class EmpPwdDaoImpl implements EmpPwdDao
{
	@Override
	public boolean validateEmployee(String empPwd) 
	{
		Connection conn;
		PreparedStatement ps;
		ResultSet rs;
		String validateEmployeePwdQuery;

		validateEmployeePwdQuery = "select * from EmpPwd where empPwd=?";
		
		try 
		{
			conn = DBUtility.establishConnection();
			ps = conn.prepareStatement(validateEmployeePwdQuery);
			ps.setString(1, empPwd);
			rs = ps.executeQuery();
			
			if(rs.next())
			{
				return true;
			}
			
		} catch (ClassNotFoundException | SQLException e) 
		{
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return false;
	}
}
