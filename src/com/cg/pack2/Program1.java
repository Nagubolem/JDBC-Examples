package com.cg.pack2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/itcompany","root","0000");
		Statement s=conn.createStatement();
		s.execute("INSERT INTO EMPLOYEE VALUES(101,'NAGU',75000,9876884),(102,'DEV',90000,876789)");
		conn.close();
		System.out.println("Data has been inserted successfully..");
	}

}
