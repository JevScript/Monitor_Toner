package br.com.estoque.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	
	private static String url = "jdbc:postgresql://localhost:5432/postoner";
	private static String password = "admin";
	private static String user = "postgres";
	private static Connection connection = null;
	
	public static Connection getConnection() {
		try {

			if(connection == null || connection.isClosed()) {
				connection = DriverManager.getConnection(url, user, password);
			}return connection;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

}
