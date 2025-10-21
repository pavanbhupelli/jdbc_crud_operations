package com.cgn.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RetriveDataFromTable {
	
	static final String url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String username="root";
	static final String pass="root";

	public static void main(String[] args) {
		
		try(Connection con=DriverManager.getConnection(url,username,pass);Statement st=con.createStatement()){
			
			String query="SELECT *FROM EMPLOYEE";
			ResultSet res=st.executeQuery(query);
			System.out.println("ENO\tENAME\t\t\tESAL\tEADDR");
			System.out.println("-------------------------------------------");
			while(res.next()) {
				int eno=res.getInt(1);
				String ename=res.getString(2);
				String nm=ename.trim();
				double esal=res.getDouble(3);
				String eaddr=res.getString(4);
				
				System.out.println(eno+"\t"+nm+"\t\t"+esal+"\t"+eaddr);
			}
		}
		catch(SQLException e) {
			
			e.printStackTrace();
		}
	}

}