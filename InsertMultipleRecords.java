package com.cgn.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertMultipleRecords {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "root";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try(Connection connection=DriverManager.getConnection(jdbc_url,username,password);
				Statement statement=connection.createStatement()){
			
			System.out.println("Enter Number of Records");
			int n=sc.nextInt();
			for(int i=0;i<n;i++) {
			
			System.out.println("Enter Employee Number");
			int eno=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Employee Name");
			String ename=sc.nextLine();
			System.out.println("Enter Employee Salary");
			double esal=sc.nextDouble();
			System.out.println("Enter Employee Address");
			String eaddr=sc.next();
			String insert="INSERT INTO EMPLOYEE(ENO,ENAME,ESAL,EADDR)VALUES("+eno+",'"+ename+"',"+esal+",'"+eaddr+"')";
			int row=statement.executeUpdate(insert);
			System.out.println(row);
			System.out.println((i+1)+" rows are inserted");
		}}
		catch(SQLException e){
			e.printStackTrace();
		}
		
		sc.close();

	}

}
