package com.cg.pack2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program3 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/itcompany","root","0000");
		Statement s=conn.createStatement();
		s.execute("delete from employee where id=105;");
		conn.close();
		System.out.println("data deleted successfully");

	}

}
