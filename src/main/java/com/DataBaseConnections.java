package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages="com")
@PropertySource("com/application.properties")
public class DataBaseConnections {
	@Value("${mysqlurl}")
	private String url;
	@Value("${mysqlpassword}")
	private String password;
	@Value("${mysqlusername}")
	private String username;
	@Value("${mysqldriver}")
	private String driverClassName;
	

	public Connection mysqlDbConnection() {
		try {
			Class.forName(driverClassName);
			Connection conn=DriverManager.getConnection(url,username,password);
			return conn; 
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private void oracleDbConnection() {
		try {
			DriverManager.getConnection("oracledbURL","user","password");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public String toString() {
		return "DataBaseConnections [url=" + url + ", password=" + password + ", username=" + username
				+ ", driverClassName=" + driverClassName + "]";
	}
	
	
}
