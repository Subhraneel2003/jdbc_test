package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import exception.InvalidStudentDataException;
import model.Student;

public class MySQLDAO implements StudentDAO {
	public boolean checkStringContainsNumber(String s) {
		for (char a : s.toCharArray()) {
			if (a > 0 && a < 9) {
				return true;
			}
		}
		return false;
	}

	public long lengthMobNo(long number) {
		long cnt = 0;
		while (number != 0) {
			cnt++;
			number = number / 10;
		}
		return cnt;
	}

	@Override
	public void addStudent(Student student, Connection connection) {
		String insert = "insert into student_details(student_id, student_name, student_email, student_age, student_mob) values (?,?,?,?,?)";

		try {
			if (student.getName() == (null) || checkStringContainsNumber(student.getName())
					|| !(student.getEmail().contains("@")) || student.getAge() < 0
					|| !(lengthMobNo(student.getMob()) == 10)) {
				System.out.println(student.getName());
				System.out.println(student.getEmail());
				System.out.println(student.getMob());
				System.out.println(student.getAge());
				System.out.println(checkStringContainsNumber(student.getName()));
				System.out.println(lengthMobNo(student.getMob()));
				throw new InvalidStudentDataException("Parameters are wrong");

			} else {
				PreparedStatement preparedStatement = connection.prepareStatement(insert);
				preparedStatement.setInt(1, student.getId());
				preparedStatement.setString(2, student.getName());
				preparedStatement.setString(3, student.getEmail());
				preparedStatement.setInt(4, student.getAge());
				preparedStatement.setLong(5, student.getMob());
				int res = preparedStatement.executeUpdate();
				if (res != 0)
					System.out.println("Insertion successfully");
				else {
					System.out.println("Insertion error");
				}
			}
		} catch (InvalidStudentDataException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<Student> getAllStudents(Connection connection, Student s) {
		List<Student> list = new ArrayList<Student>();
		String getStudents = "select * from student_details";
		PreparedStatement preparedStatement;
		try {
			preparedStatement = connection.prepareStatement(getStudents);
			ResultSet rSet = preparedStatement.executeQuery();
			if (rSet.isBeforeFirst()) {
				while (rSet.next()) {
					s.setId(rSet.getInt("student_id"));
					s.setName(rSet.getString("student_name"));
					s.setEmail(rSet.getString("student_email"));
					s.setAge(rSet.getInt("student_age"));
					s.setMob(rSet.getLong("student_mob"));
					list.add(s);
				}
			} else {
				System.out.println("No Records Found");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public void updateStudentByMobile(long mobile, String email, Student updatedStudent, Connection connection) {

		String findEmail = "update student_details set student_email=? where student_mob=?";
		try {
			if (!email.contains("@"))
				throw new InvalidStudentDataException("Email must contain @");
			else {
				PreparedStatement preparedStatement = connection.prepareStatement(findEmail);
				preparedStatement.setString(1, email);
				preparedStatement.setLong(2, mobile);
				int res = preparedStatement.executeUpdate();
				if (updatedStudent.getMob() == (mobile))
					updatedStudent.setEmail(email);
				if (res != 0) {
					System.out.println("Rows updated");
				} else {
					System.out.println("Rows not updated");
				}
			}

		} catch (InvalidStudentDataException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteStudentById(int id, Connection connection) {
		String delQuery = "delete from student_details where student_id=?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(delQuery);
			preparedStatement.setInt(1, id);
			int res = preparedStatement.executeUpdate();
			if (res != 0) {
				System.out.println("Rows updated");
			} else {
				System.out.println("Rows not updated as ID not found");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
