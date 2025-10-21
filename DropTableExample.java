package com.cgn.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTableExample {
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String username="root";
	static final String password="root";
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,username,password);
			Statement statement=connection.createStatement()){
			String sql="DROP TABLE IF EXISTS EMPLOYEE";
			statement.executeUpdate(sql);
			System.out.println("Table Dropped Successfully");
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
