package dao;

import java.sql.Connection;
import java.util.List;

import model.Student;

public interface StudentDAO {
	void addStudent(Student student, Connection connection);

	List<Student> getAllStudents(Connection connection, Student s);

	void updateStudentByMobile(long mobile, String email, Student updatedStudent, Connection connection);

	void deleteStudentById(int id, Connection connection);
}
