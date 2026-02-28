package com.Student_Management_Database_System;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dao.MySQLDAO;
import dao.StudentDAO;
import model.Student;

public class App {
	public static void main(String[] args) {
		Connection connection = null;
		Student student = new Student();
		StudentDAO obDao = new MySQLDAO();
		int choice;
		try {
			Scanner sc = new Scanner(System.in);
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/student_management_database_system?user=root&password=Jingo@2003");
			System.out.println("Connection successful");
			do {
				System.out.println("Enter your choice");
				System.out.println("1) Add a new Student\r\n" + "2) VIew all students\r\n"
						+ "3) update student details(email) by using mobileNumber\r\n"
						+ "4) delete a student by using user id\r\n" + "5) Exit");
				choice = sc.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter id");
					int id = sc.nextInt();
					System.out.println("Enter Name");
					String name = sc.next();
					System.out.println("Enter email");
					String email = sc.next();
					System.out.println("Enter age");
					int age = sc.nextInt();
					System.out.println("Enter Mobile Number");
					long mob = sc.nextLong();

					student.setId(id);
					student.setName(name);
					student.setEmail(email);
					student.setAge(age);
					student.setMob(mob);
					obDao.addStudent(student, connection);
					break;
				case 2:
					List<Student> list = new ArrayList<Student>();
					list = obDao.getAllStudents(connection, student);
					System.out.println(list);
					break;
				case 3:
					System.out.println("Enter Email");
					String emailUpdated = sc.next();
					System.out.println("Enter Mobile No");
					long mobNoUpdated = sc.nextLong();
					obDao.updateStudentByMobile(mobNoUpdated, emailUpdated, student, connection);
					break;
				case 4:
					System.out.println("Enter id");
					int idCheck = sc.nextInt();
					obDao.deleteStudentById(idCheck, connection);
				case 5:
					System.out.println("Exiting");
					break;
				default:
					System.out.println("Enter correct choice");
					break;
				}

			} while (choice != 5);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
