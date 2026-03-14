package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDataBaseOperations {
	@Autowired
	DataBaseConnections dataBaseConnections;
	@Autowired
	@Qualifier("scannerBean1")
	Scanner sc;
	
	public void insertEmployeeDetails() {
		String statement="insert into employees"
				+ "(name,salary,deptno) "
				+ "values (?,?,?);";
		sc.nextLine();
		System.out.print("Enter the name: ");
		String name=sc.nextLine();
		System.out.print("Enter the Salary: ");
		double salary=sc.nextDouble();
		System.out.print("Enter the DeptNo: ");
		int deptno=sc.nextInt();
		
		Connection conn = dataBaseConnections.mysqlDbConnection();
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(statement);
			ps.setString(1,name);
			ps.setDouble(2,salary);
			ps.setInt(3,deptno);
			
			ps.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		System.out.println("Employee Added Successfully.........");
	}
	
	
	public void getAllEmployeeDetails() {
		String statement="select * from employees;";
		
		ResultSet rs;
		
		Connection conn = dataBaseConnections.mysqlDbConnection();
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(statement);
			rs=ps.executeQuery();
			System.out.println("EmpID\tName\tSalary\tDeptNo");

			while(rs.next()) {
				System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getDouble(3)+"\t"+rs.getInt(4));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void getEmployeeById() {
		String statement="select * from employees where id=?;";
		
		System.out.print("Enter the Employee Id: ");
		int id=sc.nextInt();
		
		ResultSet rs;
		
		Connection conn = dataBaseConnections.mysqlDbConnection();
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(statement);
			ps.setInt(1,id);
			rs=ps.executeQuery();
			System.out.println("EmpID\tName\tSalary\tDeptNo");

			while(rs.next()) {
				System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getDouble(3)+"\t"+rs.getInt(4));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void updateSalByUsingDepyNo() {
		String statement="update employees set salary=? where deptno=?;";
		
		System.out.print("Enter the DeptNo: ");
		int id=sc.nextInt();
		
		System.out.print("Enter the New Salary: ");
		double sal=sc.nextDouble();
		
		
		Connection conn = dataBaseConnections.mysqlDbConnection();
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(statement);
			ps.setInt(2,id);
			ps.setDouble(1,sal);
			ps.executeUpdate();
			
			System.out.println("Suceessfully Updated Table........");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deleteEmployeeDetails() {
		
		String statement="delete from employees where id=?;";
		
		System.out.print("Enter the EmpID: ");
		int id=sc.nextInt();
		
		Connection conn = dataBaseConnections.mysqlDbConnection();
		PreparedStatement ps;
		try {
			ps = conn.prepareStatement(statement);
			ps.setInt(1,id);
			ps.executeUpdate();
			System.out.println("Employee Deleted Suceessfully........");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
//	Create a method to get all the details o the employee
//	Create a method to get employee by using id
//	Create a method to update the salary by using deptno
//	Create a method to delete the details of the employee using id
}
