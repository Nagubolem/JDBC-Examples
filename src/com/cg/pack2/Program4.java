package com.cg.pack2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Program4 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/itcompany","root","0000");
		Statement s=conn.createStatement();
		ResultSet rs=s.executeQuery("SELECT * FROM EMPLOYEE;");
		while(rs.next()) {
			System.out.print(rs.getInt(1)+" ");
			System.out.print(rs.getString(2)+" ");
			System.out.print(rs.getDouble(3)+" ");
			System.out.println(rs.getInt(4)+" ");   
			System.out.println("***********************");
		}
		conn.close();
		System.out.println("Data has been fetched successfully");
		

	}

}
