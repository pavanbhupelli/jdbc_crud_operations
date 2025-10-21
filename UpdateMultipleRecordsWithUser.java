package com.cgn.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateMultipleRecordsWithUser {

	static final String url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String pass = "root";

	static void display() {
		try (Connection con = DriverManager.getConnection(url, username, pass); Statement st = con.createStatement()) {

			String query = "SELECT *FROM EMPLOYEE";
			ResultSet res = st.executeQuery(query);
			System.out.println("ENO\tENAME\t\t\tESAL\tEADDR");
			System.out.println("-------------------------------------------");
			while (res.next()) {
				int eno = res.getInt(1);
				String ename = res.getString(2);
				String nm = ename.trim();
				double esal = res.getDouble(3);
				String eaddr = res.getString(4);

				System.out.println(eno + "\t" + nm + "\t\t" + esal + "\t" + eaddr);
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		display();
		Scanner sc = new Scanner(System.in);
		
		try (Connection con = DriverManager.getConnection(url, username, pass); Statement st = con.createStatement()) {
			
			System.out.println("Enter No Of Records to Update:");
			int n=sc.nextInt();
			for(int i=0;i<n;i++) {
			System.out.println("Enter eno to update");
			int eno = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Updated Employee Name");
			String ename = sc.nextLine();
			System.out.println("Enter updated Employee Salary");
			double esal = sc.nextDouble();
			System.out.println("Enter updated Employee Address");
			String eadd = sc.next();


			String query = "UPDATE EMPLOYEE SET ENAME='" + ename + "',ESAL=" + esal + ",EADDR='" + eadd + "' WHERE ENO ="
					+ eno;
			int res = st.executeUpdate(query);

			System.out.println(res + " rows deleted");

		}} catch (SQLException e) {
			e.printStackTrace();
		}
		display();
		sc.close();
	}

}