package com;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context=new AnnotationConfigApplicationContext(DataBaseConnections.class);
    	//System.out.println(context.getBean(DataBaseConnections.class));
    	EmployeeDataBaseOperations ebo=context.getBean(EmployeeDataBaseOperations.class);
    	
    	Scanner sc=context.getBean(Scanner.class);
    	
    	int choice=-1;
    	do {
    		System.out.println("----------Welcome to Employee Management System----------");
    		System.out.println("1. Add Employee");    	
    		System.out.println("2. Print Employees");    	
    		System.out.println("3. Get Employee by EmpId");    	
    		System.out.println("4. Update Salary By Using DeptNo.");    	
    		System.out.println("5. Delete Employee by EmpId"); 
    		System.out.println("0. Exit"); 
    		
    		System.out.println();
    		
    		System.out.print("Enter Your Choice: ");
    		choice=sc.nextInt();
    		
    		System.out.println("-----------------------------------------");

			
			switch (choice) {
			case 1:
				ebo.insertEmployeeDetails();;
				break;
			case 2:
				ebo.getAllEmployeeDetails();
				break;
			case 3:
				ebo.getEmployeeById();
				break;
			case 4:
				ebo.updateSalByUsingDepyNo();
				break;
			case 5:
				ebo.deleteEmployeeDetails();
				break;
			case 0:
				System.out.println("Thank You");
				break;
			default:
				System.out.println("Not a Valid Choice");
			}
    		
    		}
    	while(choice!=0);
    }
}
