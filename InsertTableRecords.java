package com.cgn.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTableRecords {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "root";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (Connection connection = DriverManager.getConnection(jdbc_url, username, password);
				Statement statement = connection.createStatement()) {

			Scanner sc = new Scanner(System.in);
			System.out.println("enter number of records to enter");
			int n = sc.nextInt();
			for (int i = 0; i < n; i++) {
				System.out.println("enter details of the record:"+(i+1));
				System.out.println("Enter Employee id");
				int id = sc.nextInt();
				System.out.println("Enter Employee first name");
				String f_name = sc.next();
				System.out.println("Enter Employee last name");
				String l_name = sc.next();
				System.out.println("Enter Employee email");
				String email = sc.next();
				System.out.println("Enter Employee phone number");
				String ph_no = sc.next();

				String insertSql = "INSERT INTO employees (id, f_name, l_name, email, ph_no) " + "VALUES (" + id + ", '"
						+ f_name + "', '" + l_name + "', '" + email + "', '" + ph_no + "')";

				int rowsAffected = statement.executeUpdate(insertSql);
				if (rowsAffected == 1) {
					System.out.println("Record" + (i+1) +"inserted succesfully");
				} else {
					System.out.println("failed to insert reocrd");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}


// deleteting single record without end user values.
// dlete single record 

