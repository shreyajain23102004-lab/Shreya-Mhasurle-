package com.de.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.de.dao.AdminDao;
import com.de.utility.DBUtility;

public class AdminDaoImpl implements AdminDao
{

	@Override
	public boolean validateAdmin(String adminPwd) 
	{
		Connection conn;
		PreparedStatement ps;
		ResultSet rs;
		String validateAdminQuery;

		validateAdminQuery = "select * from admin where adminPwd=?";
		
		try 
		{
			conn = DBUtility.establishConnection();
			ps = conn.prepareStatement(validateAdminQuery);
			ps.setString(1, adminPwd);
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
