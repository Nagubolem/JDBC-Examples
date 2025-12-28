package com.cg.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program1 {

	public static void main(String[] args)  {
		
		// TODO Auto-generated method stub
		Connection conn = null;
	    try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/amazon","root","0000");
			Statement s = conn.createStatement();
			s.execute("Insert into student values(15,'mani','ece','A'),(16,'sai','it','B')");

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    finally {
	    try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   }
	    System.out.println("data has been inserted successfully");

	}

}
