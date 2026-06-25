package in.kce.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	public static Connection getConnection() {
		Connection connection = null;
		try {
			// 1. Load the driver (This requires the JAR file in IntelliJ)
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// 2. Connect to your local Oracle XE database
			// Replace "your_password" with the password you chose when installing Oracle XE
			String url = "jdbc:oracle:thin:@localhost:1521:XE";
			String username = "system";
			String password = "Nikhil1102";

			connection = DriverManager.getConnection(url, username, password);
			System.out.println("Database connection successful!");

		} catch (ClassNotFoundException e) {
			System.out.println("Driver not found! Did you add the JAR file?");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Database connection failed! Check if Oracle service is running.");
			e.printStackTrace();
		}
		return connection;
	}
}